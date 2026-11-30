package ir.ironman.client;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
public class JarvisScreen extends Screen {
    public JarvisScreen(){super(Component.literal("JARVIS"));}
    @Override public void render(GuiGraphics g,int mx,int my,float p){
        renderBackground(g); int x=width/2-145,y=height/2-85;
        g.fill(x,y,x+290,y+170,0xEE081522); g.fill(x,y,x+290,y+3,0xFF00D9FF);
        g.drawCenteredString(font,"§bJ.A.R.V.I.S.",width/2,y+14,0xFFFFFF);
        g.drawString(font,"سلام، سرور. سیستم راکتور آماده است.",x+18,y+48,0xFFFFFF);
        g.drawString(font,"• زره فعال: بررسی در حال انجام",x+18,y+70,0xFF9DEBFF);
        g.drawString(font,"• مأموریت بعدی: قطعات فلزی",x+18,y+89,0xFF9DEBFF);
        g.drawCenteredString(font,"برای خروج ESC را بزن",width/2,y+142,0xFF9AB0C0);
        super.render(g,mx,my,p);
    }
    @Override public boolean isPauseScreen(){return false;}
}
