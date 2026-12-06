package com.example.tp6;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.navigation.fragment.NavHostFragment;

import com.example.tp6.databinding.ActivityListeProduitsBinding;

public class ListeProduits extends AppCompatActivity {
    Helper h;
    ListView ls;
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_liste_produits);
        h = new Helper(ListeProduits.this);
        ls=findViewById(R.id.lst);
        Cursor c=h.getAllProducts();
        SimpleCursorAdapter adapter=new SimpleCursorAdapter(ListeProduits.this,R.layout.item,c,new String[]{c.getColumnName(0),(c.getColumnName(1)),c.getColumnName(2)},new int[]{R.id.id,R.id.nom,R.id.prix},1);
        ls.setAdapter(adapter);
        ls.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                TextView t = view.findViewById(R.id.id);
                Intent x = new Intent(ListeProduits.this,Detail_produit.class);
                x.putExtra("id",t.getText().toString());
                startActivity(x);
            }
        });
    }
}