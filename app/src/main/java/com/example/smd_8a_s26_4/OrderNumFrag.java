package com.example.smd_8a_s26_4;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.ListFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class OrderNumFrag extends ListFragment {

    public interface OnOrderItemClicked{
        public void onOrderClick(int index);
    }

    OnOrderItemClicked parentActivity;

    Dashboard dashboard;


//    @Override
//    public void onAttach(@NonNull Context context) {
//        super.onAttach(context);
//        parentActivity = (OnOrderItemClicked) context;
//        dashboard = (Dashboard)context;
//
//    }

    public OrderNumFrag() {
        // Required empty public constructor
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_order_num, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ArrayList<String> orderNumbers = new ArrayList<>();
        dashboard =(Dashboard)requireContext();
        for(Order o: MyApplication.orders)
        {
            orderNumbers.add(o.getOrderNum());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_dropdown_item_1line,
                orderNumbers);

        setListAdapter(adapter);

    }

    @Override
    public void onListItemClick(@NonNull ListView l, @NonNull View v, int position, long id) {
        super.onListItemClick(l, v, position, id);
        //Toast.makeText(requireContext(), "Index : "+position, Toast.LENGTH_SHORT).show();
        //parentActivity.onOrderClick(position);

        dashboard.onClick(MyApplication.orders.get(position));
    }
}