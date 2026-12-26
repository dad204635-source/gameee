package com.example.minigames;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;

class HubScreen extends BaseScreen {
    private static final int[] COLORS = {0xFF00DDDD, 0xFFEEEE00, 0xFFAA44DD, 0xFF33CC33, 0xFFEE3333};

    HubScreen(Screen parent) {
        super("★ Мини-игры ★", parent);
    }

    @Override
    protected void init() {
        super.init();
        int x = width / 2 - 123, y = Math.max(30, height / 2 - 75);
        button("▦ Тетрис", x, y, 120, () -> client.setScreen(new TetrisScreen(this)));
        button("~ Змейка", x + 126, y, 120, () -> client.setScreen(new SnakeScreen(this)));
        button("# 2048", x, y + 26, 120, () -> client.setScreen(new Game2048Screen(this)));
        button("✹ Сапёр", x + 126, y + 26, 120, () -> client.setScreen(new MinesScreen(this)));
        button("➤ Флаппи", x, y + 52, 120, () -> client.setScreen(new FlappyScreen(this)));
        button("▬ Арканоид", x + 126, y + 52, 120, () -> client.setScreen(new ArkanoidScreen(this)));
        button("● Пинг-понг", x, y + 78, 120, () -> client.setScreen(new PongScreen(this)));
        button("✎ Рисование", x + 126, y + 78, 120, () -> client.setScreen(new PaintScreen(this)));
        button("▲ Динозаврик", x, y + 104, 120, () -> client.setScreen(new DinoScreen(this)));
        button("✦ Космос", x + 126, y + 104, 120, () -> client.setScreen(new SpaceScreen(this)));
        button("✕ Крестики-нолики", x, y + 130, 120, () -> client.setScreen(new TicTacScreen(this)));
        button("♥ Найди пару", x + 126, y + 130, 120, () -> client.setScreen(new MemoryScreen(this)));
    }

    @Override
    public void render(DrawContext ctx, int mx, int my, float delta) {
        long t = System.currentTimeMillis();
        // разноцветные кубики падают на фоне
        for (int i = 0; i < 30; i++) {
            int x = (i * 97 + 13) % Math.max(1, width);
            int y = (int) ((t / (20 + i % 5 * 6) + i * 53) % (height + 10)) - 10;
            ctx.fill(x, y, x + 6, y + 6, COLORS[i % COLORS.length] & 0x66FFFFFF);
        }
        super.render(ctx, mx, my, delta);
    }
}
