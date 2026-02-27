package com.example.e_com2

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class User(val email: String, val password: String)

object UserStore {

    private const val PREF_NAME = "users_pref"
    private const val KEY_USERS = "users_list"

    private fun getPrefs(context: Context) =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    // Load users from storage
    private fun loadUsers(context: Context): MutableList<User> {
        val json = getPrefs(context).getString(KEY_USERS, null) ?: return mutableListOf(
            User("admin@gmail.com", "admin123"),
            User("test@gmail.com", "test1234")
        )

        val list = mutableListOf<User>()
        val array = JSONArray(json)

        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            list.add(User(obj.getString("email"), obj.getString("password")))
        }
        return list
    }

    // Save users
    private fun saveUsers(context: Context, users: List<User>) {
        val array = JSONArray()
        users.forEach {
            val obj = JSONObject()
            obj.put("email", it.email)
            obj.put("password", it.password)
            array.put(obj)
        }
        getPrefs(context).edit().putString(KEY_USERS, array.toString()).apply()
    }

    fun validateLogin(context: Context, email: String, password: String): Boolean {
        return loadUsers(context).any { it.email == email && it.password == password }
    }

    fun addUser(context: Context, email: String, password: String) {
        val users = loadUsers(context)
        users.add(User(email, password))
        saveUsers(context, users)
    }
}