package com.example.expensemanager;

import android.app.DatePickerDialog;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;

import com.example.expensemanager.databinding.FragmentTransactionsBinding;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class TransactionsFragment extends Fragment {

    FragmentTransactionsBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentTransactionsBinding.inflate(getLayoutInflater());





        binding.floatingActionButton.setOnClickListener(v -> {
            AddTransactionFragment addTransactionFragment = new AddTransactionFragment();
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.content, addTransactionFragment)
                    .addToBackStack(null)
                    .commit();
        });
        return binding.getRoot();
    }
}