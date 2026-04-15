package com.angel.ejercicio2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

public class MainActivity extends AppCompatActivity {

    String []dispositivos = {"teclado", "mouse", "cursor"};
    int [] fotografias = {R.drawable.teclado, R.drawable.mouse, R.drawable.cursor};
    ViewPager2 vp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        vp = findViewById(R.id.vp);
        vp.setAdapter(new AdaptadorDispo());
        vp.setOrientation(ViewPager2.ORIENTATION_VERTICAL);
    }

    private class AdaptadorDispo extends RecyclerView.Adapter<AdaptadorDispo.AdaptadorDispoHolder> {
        @NonNull
        @Override
        public AdaptadorDispoHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new AdaptadorDispoHolder(
                    getLayoutInflater().inflate(R.layout.layoutdispositivos, parent, false)
            );
        }

        @Override
        public void onBindViewHolder(@NonNull AdaptadorDispoHolder holder, int position) {
            holder.mostrar(position);
        }

        @Override
        public int getItemCount() {
            return dispositivos.length;
        }

        class AdaptadorDispoHolder extends RecyclerView.ViewHolder{
            ImageView imvDispositivos;
            TextView txtDispositivos;
            public AdaptadorDispoHolder(@NonNull View itemView){
               super(itemView);
               imvDispositivos = itemView.findViewById(R.id.imvDispositivos);
               txtDispositivos = itemView.findViewById(R.id.txtDispostivos);
            }

            public void mostrar(int position){
                imvDispositivos.setImageResource(fotografias[position]);
                txtDispositivos.setText(dispositivos[position]);
            }
        }
    }
}