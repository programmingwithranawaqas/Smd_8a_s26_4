package com.example.smd_8a_s26_4;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

public class Dashboard extends AppCompatActivity implements OrderNumFrag.OnOrderItemClicked {


    View isPortrait;
    TextView tvDetail;
    FragmentManager manager;
    OrderDetailFrag orderDetailFrag;
    OrderNumFrag orderNumFrag;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        manager = getSupportFragmentManager();
        isPortrait = findViewById(R.id.isPortrait);
        orderDetailFrag = (OrderDetailFrag) manager.findFragmentById(R.id.orderDetailFrag);
        orderNumFrag = (OrderNumFrag) manager.findFragmentById(R.id.orderNumFrag);

        tvDetail = orderDetailFrag.requireView().findViewById(R.id.tvDetail);

        //onClick(0);

        manager.popBackStack();

        if(isPortrait != null)
        {
            manager.popBackStack();
            //Toast.makeText(this, "Portrait mode", Toast.LENGTH_SHORT).show();
            manager.beginTransaction()
                    .show(orderNumFrag)
                    .hide(orderDetailFrag)
                    .commit();
        }
        else
        {
            Toast.makeText(this, "Landscape mode", Toast.LENGTH_SHORT).show();

            manager.beginTransaction()
                    .show(orderNumFrag)
                    .show(orderDetailFrag)
                    .commit();
        }

    }

    @Override
    public void onOrderClick(int index) {
        Toast.makeText(this, "Dashboard Index : "+index, Toast.LENGTH_SHORT).show();
    }

    public void onClick(Order order)
    {
       // Toast.makeText(this, "Dashboard Index : "+MyApplication.orders.get(index).getOrderDetail(), Toast.LENGTH_SHORT).show();
       tvDetail.setText(order.getOrderDetail());

        if(isPortrait != null)
        {
            //Toast.makeText(this, "Portrait mode", Toast.LENGTH_SHORT).show();
            manager.beginTransaction()
                    .hide(orderNumFrag)
                    .show(orderDetailFrag)
                    .addToBackStack(null)
                    .commit();
        }
    }
}