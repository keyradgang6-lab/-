package ir.ironman.client;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
public class IntroScreen extends Screen {
    private int age=0;
    public IntroScreen(){super(Component.literal("آغاز داستان"));}
    @Override public void tick(){super.tick(); age++;}
    @Override public void render(GuiGraphics g,int mx,int my,float p){
        float fade=Math.min(1f,age/35f); int alpha=(int)(fade*230);
        g.fill(0,0,width,height,0xFF03070D);
        int c=(alpha<<24)|0x00142130; g.fill(width/2-170,height/2-65,width/2+170,height/2+65,c);
        g.fill(width/2-170,height/2-65,width/2+170,height/2-62,0xFF00CFFF);
        g.drawCenteredString(font,"§bپروندهٔ صفر: تولد زره",width/2,height/2-45,0xFFFFFFFF);
        String line=age<100?"از آسمان، زرهی ناشناس فرود می‌آید...":age<190?"رقیب: «تو هرگز از من قوی‌تر نمی‌شوی.»":age<270?"پس از درگیری، راکتور روشن می‌شود و فرصت فرار پیدا می‌کنی.":"تصویر محو می‌شود... داستان تو از اینجا آغاز می‌شود.";
        g.drawCenteredString(font,line,width/2,height/2-5,0xFFE7F7FF);
        g.drawCenteredString(font,"§7این میان‌پردهٔ روایی اولیه است؛ صحنهٔ سه‌بعدی و انیمیشن مبارزه هنوز پیاده‌سازی نشده.",width/2,height/2+35,0xFFB5C6D4);
        g.drawCenteredString(font,"ESC برای بستن",width/2,height/2+80,0xFF91A9B8);
    }
    @Override public boolean isPauseScreen(){return false;}
}
