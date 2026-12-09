package net.irisshaders.batchedentityrendering.impl;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BufferSegmentRenderer {
	private static final Logger LOGGER = LoggerFactory.getLogger("Iris/BufferSegmentRenderer");

	public BufferSegmentRenderer() {
	}

	/**
	 * Sets up the render type, draws the buffer, and then tears down the render type.
	 */
	public void draw(BufferSegment segment) {
		if (segment.renderedBuffer() != null) {
			segment.type().setupRenderState();
			drawInner(segment);
			segment.type().clearRenderState();
		}
	}

	/**
	 * Like draw(), but it doesn't setup / tear down the render type.
	 */
	public void drawInner(BufferSegment segment) {
		if (segment.renderedBuffer() == null) {
			return;
		}
		try {
			BufferUploader.drawWithShader(segment.renderedBuffer());
		} catch (Throwable t) {
			LOGGER.error("Failed to draw buffer segment", t);
		}
	}
}
