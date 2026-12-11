
package com.example.universaldynamicisland

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class IslandApp(
    val packageName: String,
    val displayName: String,
    val iconUri: String? = null,
    val enabled: Boolean = true,
    val iconGroup: String? = null
)

class AppRegistry(context: Context) {

    private val preferences =
        context.getSharedPreferences(
            "island_apps",
            Context.MODE_PRIVATE
        )

    fun getAll(): List<IslandApp> {
        val result = mutableListOf<IslandApp>()

        val saved = preferences.getString("apps", "[]")
            ?: "[]"

        try {
            val array = JSONArray(saved)

            for (i in 0 until array.length()) {
                val item = array.getJSONObject(i)

                result.add(
                    IslandApp(
                        packageName = item.getString("packageName"),
                        displayName = item.getString("displayName"),
                        iconUri = item.optString("iconUri")
                            .takeIf { it.isNotEmpty() },
                        enabled = item.optBoolean("enabled", true),
                        iconGroup = item.optString("iconGroup")
                            .takeIf { it.isNotEmpty() }
                    )
                )
            }
        } catch (_: Exception) {
            return emptyList()
        }

        return result
    }

    fun save(app: IslandApp) {
        val apps = getAll().toMutableList()

        val index = apps.indexOfFirst {
            it.packageName == app.packageName
        }

        if (index >= 0) {
            apps[index] = app
        } else {
            apps.add(app)
        }

        saveAll(apps)
    }

    fun remove(packageName: String) {
        saveAll(
            getAll().filter {
                it.packageName != packageName
            }
        )
    }

    private fun saveAll(apps: List<IslandApp>) {
        val array = JSONArray()

        apps.forEach { app ->
            val item = JSONObject().apply {
                put("packageName", app.packageName)
                put("displayName", app.displayName)
                put("iconUri", app.iconUri ?: "")
                put("enabled", app.enabled)
                put("iconGroup", app.iconGroup ?: "")
            }

            array.put(item)
        }

        preferences.edit()
            .putString("apps", array.toString())
            .apply()
    }
}
