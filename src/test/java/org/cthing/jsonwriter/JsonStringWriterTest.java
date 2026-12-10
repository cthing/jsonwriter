/*
 * Copyright 2026 C Thing Software
 * SPDX-License-Identifier: Apache-2.0
 */

package org.cthing.jsonwriter;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


public class JsonStringWriterTest {

    @Test
    void testToString1() throws IOException {
        final JsonStringWriter writer = new JsonStringWriter();
        writer.object(obj -> obj.member("name", "value"));

        assertThat(writer.toString()).isEqualTo("{\"name\":\"value\"}");
    }

    @Test
    void testToString2() throws IOException {
        final JsonStringWriter writer = new JsonStringWriter();
        writer.setPrettyPrint(true);
        writer.object(obj -> obj.member("name", "value"));

        assertThat(writer.toString()).isEqualTo("""
                                                {
                                                    "name": "value"
                                                }
                                                """);
    }
}
