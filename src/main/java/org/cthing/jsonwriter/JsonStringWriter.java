/*
 * Copyright 2026 C Thing Software
 * SPDX-License-Identifier: Apache-2.0
 */

package org.cthing.jsonwriter;

import java.io.StringWriter;


/**
 * A {@link JsonWriter} that writes its output to a string. The JSON string can be obtained by calling
 * the {@link #toString()} method.
 */
public class JsonStringWriter extends JsonWriter {

    /**
     * Constructs a JSON writer that writes its output to a string.
     */
    public JsonStringWriter() {
        super(new StringWriter());
    }

    /**
     * Obtains the writer's output as a JSON string.
     *
     * @return JSON string
     */
    @Override
    public String toString() {
        return getWriter().toString();
    }
}
