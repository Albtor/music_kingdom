package com.example.wildrunning

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.wildrunning.ValidateEmail.Companion.pat
import java.util.regex.Matcher
import java.util.regex.Pattern


class Authentication {
    companion object{
        var pat: Pattern?= null
        var mat: Matcher?= null

        fun isEmailOk(email:String): Boolean{
            pat = Pattern.compile("^[\\w\\-\\_\\+]+(\\.[\\w\\-\\_]+)*@([A-Za-z0-9-]+\\.)+[A-Za-z]{2,4}$")
            mat = pat!!.matcher(email)
            return mat!!.find()
        }
    }
}

fun isValidEmail(email: String): Boolean {
    var pattern = Pattern.compile("^[\\w\\-\\_\\+]+(\\.[\\w\\-\\_]+)*@([A-Za-z0-9-]+\\.)+[A-Za-z]{2,4}$")
    val matcher = pattern.matcher(email)
    return matcher.matches()
}

fun isValidPassword(password: String): Boolean {
    val pattern = Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{7,}$")
    return pattern.matches(password)
}