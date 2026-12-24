package br.com.adriel.calculadora;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class MainActivity extends Activity {
    private LinearLayout root, keys;
    private TextView display, history, counter;
    private String expression = "";
    private int calculations = 0;
    private boolean justSolved = false;
    private final int bg = Color.rgb(12, 17, 29), panel = Color.rgb(23, 31, 48);
    private final int accent = Color.rgb(104, 137, 255), white = Color.rgb(241, 245, 255);

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        showCalculator();
    }
    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); return d;
    }
    private TextView text(String s, int size, int color) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL); return t;
    }
    private void showCalculator() {
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 18, 22, 18); root.setBackgroundColor(bg); setContentView(root);
        TextView title = text("CALCULADORA", 17, white); title.setTypeface(null, Typeface.BOLD);
        root.addView(title, new LinearLayout.LayoutParams(-1, 48));
        counter = text("Modo gratuito  •  " + calculations + "/10 contas", 13, 0xFF9EABC5);
        root.addView(counter, new LinearLayout.LayoutParams(-1, 32));
        LinearLayout screen = new LinearLayout(this); screen.setGravity(Gravity.BOTTOM|Gravity.RIGHT);
        screen.setOrientation(LinearLayout.VERTICAL); screen.setPadding(18, 12, 18, 16); screen.setBackground(shape(panel, 24));
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, 0, 1); sp.setMargins(0,12,0,18); root.addView(screen, sp);
        history = text(" ", 18, 0xFF9EABC5); history.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
        screen.addView(history, new LinearLayout.LayoutParams(-1, 42));
        display = text("0", 42, white); display.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
        display.setSingleLine(true); screen.addView(display, new LinearLayout.LayoutParams(-1, 72));
        keys = new LinearLayout(this); keys.setOrientation(LinearLayout.VERTICAL); root.addView(keys, new LinearLayout.LayoutParams(-1, 0, 2));
        String[][] rows = {{"AC","⌫","%","÷"},{"7","8","9","×"},{"4","5","6","−"},{"1","2","3","+"},{"±","0",".","="}};
        for (String[] row : rows) {
            LinearLayout line = new LinearLayout(this); line.setOrientation(LinearLayout.HORIZONTAL);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1,0,1); lp.setMargins(0,4,0,4); keys.addView(line,lp);
            for (String key : row) {
                TextView button = text(key, 23, white); button.setGravity(Gravity.CENTER); button.setTypeface(null,Typeface.BOLD);
                int c = key.equals("=") ? accent : ("÷×−+%".contains(key) || key.equals("AC") || key.equals("⌫") ? 0xFF293752 : panel);
                button.setBackground(shape(c, 18));
                LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(0,-1,1); bp.setMargins(4,0,4,0); line.addView(button,bp);
                button.setOnClickListener(v -> press(key));
            }
        }
    }
    private void press(String k) {
        if (k.equals("AC")) { expression=""; history.setText(" "); justSolved=false; update(); return; }
        if (k.equals("⌫")) { if (!expression.isEmpty()) expression=expression.substring(0,expression.length()-1); update(); return; }
        if (k.equals("=")) {
            if (expression.isEmpty()) return;
            try {
                double result = new Parser(expression).parse();
                history.setText(expression.replace("*","×").replace("/","÷")+"  =");
                expression = format(result); justSolved=true; calculations++; update();
                if (calculations >= 10) showPremiumDemo();
            } catch (Exception e) { display.setText("Erro"); expression=""; }
            return;
        }
        if (k.equals("±")) { if (!expression.isEmpty()) expression = expression.startsWith("-") ? expression.substring(1) : "-"+expression; update(); return; }
        if (justSolved && "0123456789.".contains(k)) { expression=""; history.setText(" "); }
        justSolved=false;
        String add = k.equals("×")?"*":k.equals("÷")?"/":k.equals("−")?"-":k;
        if (k.equals("%")) add = "/100";
        expression += add; update();
    }
    private void update() { display.setText(expression.isEmpty()?"0":expression.replace("*","×").replace("/","÷").replace("-","−")); counter.setText("Modo gratuito  •  "+calculations+"/10 contas"); }
    private String format(double v) {
        if (Double.isNaN(v)||Double.isInfinite(v)) throw new ArithmeticException();
        DecimalFormat f = new DecimalFormat("0.##########", DecimalFormatSymbols.getInstance(Locale.US));
        return f.format(v);
    }
    private void showPremiumDemo() {
        LinearLayout page = new LinearLayout(this); page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER); page.setPadding(28,30,28,24); page.setBackgroundColor(bg); setContentView(page);
        TextView tag = text("DEMONSTRAÇÃO • SEM COBRANÇA",12,0xFFFFD27A); tag.setGravity(Gravity.CENTER);
        page.addView(tag,new LinearLayout.LayoutParams(-1,42));
        TextView icon = text("✦",52,accent); icon.setGravity(Gravity.CENTER); page.addView(icon,new LinearLayout.LayoutParams(-1,80));
        TextView h = text("Conheça o Premium",30,white); h.setGravity(Gravity.CENTER); h.setTypeface(null,Typeface.BOLD);
        page.addView(h,new LinearLayout.LayoutParams(-1,58));
        TextView sub = text("Uma experiência sem limites para seus cálculos.",16,0xFFB5C0D5); sub.setGravity(Gravity.CENTER);
        page.addView(sub,new LinearLayout.LayoutParams(-1,60));
        LinearLayout card = new LinearLayout(this); card.setOrientation(LinearLayout.VERTICAL); card.setPadding(22,18,22,18); card.setBackground(shape(panel,22));
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1,-2); cp.setMargins(0,24,0,24); page.addView(card,cp);
        TextView plan = text("PREMIUM • PLANO DEMONSTRATIVO",13,accent); card.addView(plan);
        TextView price = text("R$ 9,90  /  mês",25,white); price.setTypeface(null,Typeface.BOLD); card.addView(price);
        TextView note = text("Preço ilustrativo. Nenhuma assinatura ou pagamento será iniciado.",13,0xFFB5C0D5); note.setPadding(0,12,0,0); card.addView(note);
        TextView feature = text("✓  Cálculos ilimitados\n✓  Histórico de operações\n✓  Sem interrupções",15,white); feature.setPadding(0,18,0,0); card.addView(feature);
        TextView fake = text("ASSINAR (APENAS DEMONSTRAÇÃO)",13,white); fake.setGravity(Gravity.CENTER); fake.setBackground(shape(accent,18));
        LinearLayout.LayoutParams fp = new LinearLayout.LayoutParams(-1,56); fp.setMargins(0,6,0,12); page.addView(fake,fp);
        fake.setOnClickListener(v -> Toast.makeText(this,"Esta é somente uma demonstração. Nenhuma cobrança foi feita.",Toast.LENGTH_LONG).show());
        TextView instruction = text("Para fechar, arraste o controle até o final →",13,0xFFB5C0D5); instruction.setGravity(Gravity.CENTER); page.addView(instruction,new LinearLayout.LayoutParams(-1,42));
        SeekBar slider = new SeekBar(this); slider.setMax(100); page.addView(slider,new LinearLayout.LayoutParams(-1,48));
        slider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s,int p,boolean u) { if(p>=95) showCalculator(); }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) { if(s.getProgress()<95) s.setProgress(0); }
        });
    }
    static class Parser {
        final String s; int p=0;
        Parser(String s){this.s=s;}
        void ws(){while(p<s.length()&&Character.isWhitespace(s.charAt(p)))p++;}
        boolean eat(char c){ws();if(p<s.length()&&s.charAt(p)==c){p++;return true;}return false;}
        double parse(){double x=expr();ws();if(p!=s.length())throw new RuntimeException();return x;}
        double expr(){double x=term();while(true){if(eat('+'))x+=term();else if(eat('-'))x-=term();else return x;}}
        double term(){double x=factor();while(true){if(eat('*'))x*=factor();else if(eat('/'))x/=factor();else return x;}}
        double factor(){ws();if(eat('+'))return factor();if(eat('-'))return -factor();if(eat('(')){double x=expr();if(!eat(')'))throw new RuntimeException();return x;}int st=p;while(p<s.length()&&(Character.isDigit(s.charAt(p))||s.charAt(p)=='.'))p++;if(st==p)throw new RuntimeException();return Double.parseDouble(s.substring(st,p));}
    }
}
