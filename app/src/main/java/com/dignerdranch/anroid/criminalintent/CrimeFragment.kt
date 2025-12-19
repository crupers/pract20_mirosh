package com.dignerdranch.anroid.criminalintent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.DatePicker

import android.widget.EditText
import android.widget.Toast
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar


class CrimeFragment : Fragment() {
    private lateinit var crime: Crime
    private lateinit var titleField: EditText
    private lateinit var dateButton: Button
    private lateinit var solvedCheckBox: CheckBox
private lateinit var fab:FloatingActionButton



    private companion object {
        const val REQUEST_DATE = 0
        const val REQUEST_CONTACT = 1
        const val REQUEST_CALL_PHONE = 2
        const val DATE_FORMAT = "EEE, MMM, dd"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        crime = Crime()
    }



    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {

        val view = inflater.inflate(R.layout.fragment_crime, container, false)
        titleField = view.findViewById(R.id.crime_title)
        dateButton = view.findViewById(R.id.crime_date)
        solvedCheckBox = view.findViewById(R.id.crime_solved)
        fab = view.findViewById(R.id.fab)
        solvedCheckBox.isEnabled = false
        dateButton.apply {
            text = crime.date.toString()
            isEnabled = false


        }

        return view
    }




    override fun onStart() {
        super.onStart()

        val titleWatcher = object : TextWatcher {
            override fun beforeTextChanged(
                sequence: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
                // Пустая реализация
            }

            override fun onTextChanged(
                sequence: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                crime.title = sequence.toString()
                Update()
            }
            override fun afterTextChanged(sequence: Editable?) {
                // Пустая реализация
            }
        }
        titleField.addTextChangedListener(titleWatcher)

        solvedCheckBox.apply {
            setOnCheckedChangeListener { _, isChecked ->
                crime.isSolved = isChecked
                Update()
            }
        }
    }
    private fun Update() {
        val hasText = titleField.text.toString().trim().isNotEmpty()
        val isChecked = solvedCheckBox.isChecked
        solvedCheckBox.isEnabled = hasText
        dateButton.isEnabled = hasText && isChecked
        if (!hasText) {
            solvedCheckBox.isChecked = false
            crime.isSolved = false
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        fab.setOnClickListener { fabView ->
            Snackbar.make(fabView, "FAB кликнут", Snackbar.LENGTH_SHORT).show()
        }

    }
    

}