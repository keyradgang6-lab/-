package ir.ironman.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SkillTreeScreen extends Screen {
    public SkillTreeScreen() { super(Component.literal("درخت مهارت آیرون من")); }
    @Override public void render(GuiGraphics g, int mx, int my, float partial) {
        renderBackground(g);
        int cx=width/2, top=24;
        g.fill(22,18,width-22,height-18,0xE5101926);
        g.fill(22,18,width-22,21,0xFF00C8FF);
        g.drawCenteredString(font,"§bدرخت مهارت | مسیر ارتقای زره",cx,top,0xFFFFFF);
        node(g,cx,70,"⚡","راکتور","کلید R",0xFF147F9F);
        node(g,cx-115,150,"✦","پالس انرژی","کلید R",0xFF285B91);
        node(g,cx,150,"⬆","پرواز","کلید F",0xFF285B91);
        node(g,cx+115,150,"◆","زره تقویت‌شده","پس از Mark 2",0xFF285B91);
        g.drawCenteredString(font,"برای بازکردن مهارت‌های بعدی، مأموریت‌ها و قطعات را کامل کن.",cx,height-42,0xFFB7DCE8);
        g.drawCenteredString(font,"ESC  بستن",cx,height-27,0xFF8A9AA8);
        super.render(g,mx,my,partial);
    }
    private void node(GuiGraphics g,int x,int y,String symbol,String name,String key,int color) {
        g.fill(x-45,y-12,x+45,y+47,0xFF07111B);
        g.fill(x-45,y-12,x+45,y-9,color);
        g.drawCenteredString(font,symbol,x,y-5,0xFF69E6FF);
        g.drawCenteredString(font,name,x,y+14,0xFFFFFFFF);
        g.drawCenteredString(font,key,x,y+29,0xFFB5C9D8);
    }
    @Override public boolean isPauseScreen() { return false; }
}
