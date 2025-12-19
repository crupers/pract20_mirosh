package com.dignerdranch.anroid.criminalintent
import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import com.google.android.material.chip.Chip
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val currentFragment = supportFragmentManager
            .findFragmentById(R.id.fragment_container)

        if (currentFragment == null) {
            val fragment = CrimeFragment()
            supportFragmentManager
                .beginTransaction()
                .add(R.id.fragment_container, fragment)
                .commit()
        }

fun clicks (view: View){

            val chip = this.findViewById<Chip>(R.id.crime_solved)
            chip.setOnCheckedChangeListener(){
                    _, isChecked -> val message = if (isChecked) "snackBar включен"
            else "snackBar выключен"

                Snackbar.make(view, message, Snackbar.LENGTH_SHORT).show()
            }
}


    }
}