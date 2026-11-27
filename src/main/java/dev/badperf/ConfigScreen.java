package dev.badperf;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.GameOptions;
import net.minecraft.text.Text;

import java.util.function.Supplier;

public class ConfigScreen extends Screen {
    private static final int[] ENTITY_STEPS = {0, 32, 48, 64, 96, 128};
    private static final int[] BLOCK_STEPS = {0, 24, 32, 48, 64, 96};
    private static final int[] PARTICLE_STEPS = {100, 75, 50, 25, 0};
    private static final int[] FPS_STEPS = {0, 5, 10, 15, 30, 60};

    private final Screen parent;
    private boolean boosted = false;

    public ConfigScreen(Screen parent) {
        super(Text.literal("Bad Performance - Pengaturan"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        Config c = Config.get();

        option(0, 0, () -> "Mod: " + onOff(c.enabled), () -> c.enabled = !c.enabled);
        option(1, 0, () -> "Tampilkan FPS: " + onOff(c.showFps), () -> c.showFps = !c.showFps);
        option(0, 1, () -> "Jarak Entity: " + blocks(c.entityDistance),
                () -> c.entityDistance = next(ENTITY_STEPS, c.entityDistance));
        option(1, 1, () -> "Jarak Block Entity: " + blocks(c.blockEntityDistance),
                () -> c.blockEntityDistance = next(BLOCK_STEPS, c.blockEntityDistance));
        option(0, 2, () -> "Partikel: " + c.particlePercent + "%",
                () -> c.particlePercent = next(PARTICLE_STEPS, c.particlePercent));
        option(1, 2, () -> "FPS Background: " + (c.unfocusedFps == 0 ? "Vanilla" : c.unfocusedFps),
                () -> c.unfocusedFps = next(FPS_STEPS, c.unfocusedFps));
        option(0, 3, () -> "Hujan/Salju: " + shown(c.disableWeather), () -> c.disableWeather = !c.disableWeather);
        option(1, 3, () -> "Awan: " + shown(c.disableClouds), () -> c.disableClouds = !c.disableClouds);
        option(0, 4, () -> "Langit: " + shown(c.disableSky), () -> c.disableSky = !c.disableSky);

        addDrawableChild(ButtonWidget.builder(
                Text.literal(boosted ? "Boost diterapkan!" : "BOOST FPS (1 klik)"),
                button -> {
                    applyBoost();
                    boosted = true;
                    clearAndInit();
                }).dimensions(columnX(1), rowY(4), 150, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Reset Setting Mod"), button -> {
            Config.reset();
            boosted = false;
            clearAndInit();
        }).dimensions(columnX(0), rowY(5) + 8, 150, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Selesai"), button -> close())
                .dimensions(columnX(1), rowY(5) + 8, 150, 20).build());
    }

    private void option(int column, int row, Supplier<String> label, Runnable change) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label.get()), button -> {
            change.run();
            button.setMessage(Text.literal(label.get()));
            Config.save();
        }).dimensions(columnX(column), rowY(row), 150, 20).build());
    }

    /** Preset agresif. Ikut mengubah Video Settings vanilla. */
    private void applyBoost() {
        Config c = Config.get();
        c.enabled = true;
        c.entityDistance = 48;
        c.blockEntityDistance = 32;
        c.particlePercent = 25;
        c.disableWeather = true;
        c.disableClouds = true;
        Config.save();

        if (client == null) return;
        GameOptions o = client.options;
        o.getViewDistance().setValue(Math.min(o.getViewDistance().getValue(), 8));
        o.getSimulationDistance().setValue(Math.min(o.getSimulationDistance().getValue(), 6));
        o.getEntityDistanceScaling().setValue(Math.min(o.getEntityDistanceScaling().getValue(), 0.75));
        o.getBiomeBlendRadius().setValue(0);
        o.getEntityShadows().setValue(false);
        o.getEnableVsync().setValue(false);
        o.write();
    }

    private int columnX(int column) {
        return width / 2 - 154 + column * 158;
    }

    private int rowY(int row) {
        return Math.max(36, height / 2 - 78) + row * 24;
    }

    private static int next(int[] steps, int current) {
        for (int i = 0; i < steps.length; i++) {
            if (steps[i] == current) return steps[(i + 1) % steps.length];
        }
        return steps[0];
    }

    private static String onOff(boolean value) {
        return value ? "ON" : "OFF";
    }

    private static String shown(boolean disabled) {
        return disabled ? "Disembunyikan" : "Tampil";
    }

    private static String blocks(int value) {
        return value == 0 ? "Vanilla" : value + " blok";
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, rowY(0) - 22, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer,
                Text.literal("BOOST juga mengubah Video Settings Minecraft"),
                width / 2, rowY(5) + 34, 0xFFAAAAAA);
    }

    @Override
    public void close() {
        Config.save();
        if (client != null) client.setScreen(parent);
    }
}
