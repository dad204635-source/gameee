package com.example.minigames;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

class TicTacScreen extends BaseScreen {
    private static final int[][] LINES = {{0,1,2},{3,4,5},{6,7,8},{0,3,6},{1,4,7},{2,5,8},{0,4,8},{2,4,6}};
    private final int[] g = new int[9]; // 1 — игрок, 2 — бот
    private final Random random = new Random();

    TicTacScreen(Screen parent) {
        super("Крестики-нолики", parent);
    }

    private boolean wins(int who) {
        for (int[] l : LINES)
            if (g[l[0]] == who && g[l[1]] == who && g[l[2]] == who) return true;
        return false;
    }

    private boolean full() {
        for (int v : g) if (v == 0) return false;
        return true;
    }

    private void botMove() {
        // сначала выиграть, потом помешать игроку
        for (int who : new int[]{2, 1})
            for (int i = 0; i < 9; i++) {
                if (g[i] != 0) continue;
                g[i] = who;
                boolean w = wins(who);
                g[i] = 0;
                if (w) {
                    g[i] = 2;
                    return;
                }
            }
        List<Integer> free = new ArrayList<>();
        for (int i = 0; i < 9; i++) if (g[i] == 0) free.add(i);
        g[g[4] == 0 ? 4 : free.get(random.nextInt(free.size()))] = 2;
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (super.mouseClicked(click, doubled)) return true;
        if (wins(1) || wins(2) || full()) {
            client.setScreen(new TicTacScreen(parent));
            return true;
        }
        double x = click.x() - (width / 2 - 60), y = click.y() - 40;
        if (x >= 0 && y >= 0 && x < 120 && y < 120) {
            int i = (int) y / 40 * 3 + (int) x / 40;
            if (g[i] == 0) {
                g[i] = 1;
                if (!wins(1) && !full()) botMove();
            }
        }
        return true;
    }

    @Override
    public void render(DrawContext ctx, int mx, int my, float delta) {
        super.render(ctx, mx, my, delta);
        for (int i = 0; i < 9; i++) {
            int x = width / 2 - 60 + i % 3 * 40, y = 40 + i / 3 * 40;
            ctx.fill(x + 1, y + 1, x + 39, y + 39, 0xFF333344);
            if (g[i] != 0)
                ctx.drawCenteredTextWithShadow(textRenderer, g[i] == 1 ? "X" : "O", x + 20, y + 16,
                        g[i] == 1 ? 0xFF66EEFF : 0xFFFF6688);
        }
        center(ctx, wins(1) ? "Победа! Клик — заново" : wins(2) ? "Бот выиграл. Клик — заново"
                : full() ? "Ничья. Клик — заново" : "Твой ход: X", height - 16);
    }
}
