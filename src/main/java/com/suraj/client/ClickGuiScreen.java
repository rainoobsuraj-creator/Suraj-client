
package com.suraj.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {

    private static final int PANEL_WIDTH = 230;
    private static final int ROW_HEIGHT = 25;

    public ClickGuiScreen() {
        super(Text.literal("Suraj Client"));
    }

    @Override
    public void render(DrawContext context, int mouseX,
                       int mouseY, float delta) {

        renderBackground(context, mouseX, mouseY, delta);

        int x = (width - PANEL_WIDTH) / 2;
        int y = Math.max(12, (height - 250) / 2);

        context.fill(x, y, x + PANEL_WIDTH, y + 250, 0xEE101018);
        context.fill(x, y, x + PANEL_WIDTH, y + 30, 0xFF7627C7);

        context.drawText(textRenderer, "SURAJ CLIENT",
                x + 10, y + 10, 0xFFFFFFFF, false);

        context.drawText(textRenderer, "Right Shift - close menu",
                x + 10, y + 35, 0xFFB9A5D0, false);

        int rowY = y + 58;

        for (Module module : ModuleManager.getModules()) {

            int color = module.isEnabled()
                    ? 0xFF63309A
                    : 0xFF292933;

            context.fill(x + 10, rowY,
                    x + PANEL_WIDTH - 10, rowY + ROW_HEIGHT - 3,
                    color);

            String label = module.getName()
                    + (module.isEnabled() ? " ON" : " OFF");

            context.drawText(textRenderer, label,
                    x + 17, rowY + 6, 0xFFFFFFFF, false);

            rowY += ROW_HEIGHT;
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY,
                                int button) {

        if (button == 0) {
            int x = (width - PANEL_WIDTH) / 2;
            int y = Math.max(12, (height - 250) / 2);
            int rowY = y + 58;

            for (Module module : ModuleManager.getModules()) {

                if (mouseX >= x + 10
                        && mouseX <= x + PANEL_WIDTH - 10
                        && mouseY >= rowY
                        && mouseY <= rowY + ROW_HEIGHT - 3) {

                    module.toggle();
                    return true;
                }

                rowY += ROW_HEIGHT;
            }
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
