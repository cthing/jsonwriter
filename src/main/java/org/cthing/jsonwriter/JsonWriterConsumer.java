/*
 * Copyright 2026 C Thing Software
 * SPDX-License-Identifier: Apache-2.0
 */

package org.cthing.jsonwriter;

import java.io.IOException;

import org.jspecify.annotations.NullUnmarked;


/**
 * A version of the {@link java.util.function.Consumer} interface that takes a {@link JsonWriter} and can
 * throw an {@link IOException}.
 */
@FunctionalInterface
@NullUnmarked
public interface JsonWriterConsumer {

    /**
     * Provides a {@link JsonWriter}.
     *
     * @param writer JSON writer to provide
     * @throws IOException if there is a problem calling the method
     */
    void accept(JsonWriter writer) throws IOException;
}
