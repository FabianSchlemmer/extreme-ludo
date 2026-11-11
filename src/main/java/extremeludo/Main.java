package extremeludo;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;

public class Main {
    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Extreme Ludo");
        config.setWindowedMode(800, 800);
        config.setBackBufferConfig(8, 8, 8, 8, 16, 0, 32);

        new Lwjgl3Application(new ExtremeLudo(), config);
    }
}

