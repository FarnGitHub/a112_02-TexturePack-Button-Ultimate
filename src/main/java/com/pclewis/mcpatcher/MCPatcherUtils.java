package com.pclewis.mcpatcher;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.zip.ZipFile;

import net.fabricmc.loader.api.FabricLoader;

/**
 * Collection of static methods available to mods at runtime.  This class is always injected into
 * the output minecraft jar.
 */
public class MCPatcherUtils {

	public static boolean debug = false;

	public static void log(String format, Object... params) {
		if (debug) {
			System.out.printf(format + "\n", params);
		}
	}

	public static void warn(String format, Object... params) {
		System.out.printf("WARNING: " + format + "\n", params);
	}

	public static void close(Closeable closeable) {
		if (closeable != null) {
			try {
				closeable.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
}
