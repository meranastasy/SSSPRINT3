package ru.samsung.gamestudio.objects;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import java.util.Random;

import ru.samsung.gamestudio.GameSettings;

public class BonusObject extends GameObject {
    private static final int paddingHorizontal = 30;

    public BonusObject(int width, int height, String texturePath, World world) {
        super(
                texturePath,
                width / 2 + paddingHorizontal + new Random().nextInt((int)(GameSettings.SCREEN_WIDTH - 2 * paddingHorizontal - width)),
                GameSettings.SCREEN_HEIGHT + height / 2,
                width, height,
                GameSettings.BONUS_BIT,
                world
        );
        body.setLinearVelocity(new Vector2(0, -GameSettings.BONUS_VELOCITY));
    }

    public boolean isInFrame() {
        return getY() + height / 2 > 0;
    }
}