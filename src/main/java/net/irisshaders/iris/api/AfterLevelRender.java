package net.irisshaders.iris.api;

import java.util.ArrayList;
import java.util.List;

/**
 * Callbacks that run right after Iris has written the finished world image to the main framebuffer.
 * <p>
 * Mods that draw world-space geometry should use this instead of the end of {@code LevelRenderer#renderLevel},
 * because Iris draws its final pass at the end of that method and that pass covers everything drawn before it.
 */
public final class AfterLevelRender {
	private static final List<Runnable> CALLBACKS = new ArrayList<>();

	private AfterLevelRender() {
	}

	public static void register(Runnable callback) {
		CALLBACKS.add(callback);
	}

	public static void run() {
		for (Runnable callback : CALLBACKS) {
			try {
				callback.run();
			} catch (Throwable t) {
				// One broken mod must not stop the frame.
				t.printStackTrace();
			}
		}
	}
}
