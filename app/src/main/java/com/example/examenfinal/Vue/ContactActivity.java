package com.example.examenfinal.Vue;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.ViewSwitcher;

import com.example.examenfinal.R;
import com.google.android.material.snackbar.Snackbar;

public class ContactActivity extends AppCompatActivity {

    private ImageSwitcher imageSwitcher;
    private Button btnPrev;
    private Button btnNext;
    private String[] imageNames = {"diapo1", "diapo2", "diapo3", "diapo4", "diapo5"};
    private View linearLayout;
    private int currentIndex;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        imageSwitcher = findViewById(R.id.imageSwitcher);
        btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);
        linearLayout = findViewById(R.id.linearLayout);

        //Créer les animations
        Animation out = AnimationUtils.loadAnimation(this, android.R.anim.fade_out);
        Animation in = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);

        //Mettre les animations dans le carouseel (ImageSwitcher)
        imageSwitcher.setAnimation(out);
        imageSwitcher.setAnimation(in);

        //Créer le caroussel
        imageSwitcher.setFactory(new ViewSwitcher.ViewFactory() {
            @Override
            public View makeView() {
                ImageView imageView = new ImageView(getApplicationContext());
                imageView.setBackgroundColor(Color.BLACK);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                ImageSwitcher.LayoutParams params= new ImageSwitcher.LayoutParams(
                        ActionBar.LayoutParams.MATCH_PARENT,
                        ActionBar.LayoutParams.MATCH_PARENT);
                imageView.setLayoutParams(params);
                return imageView;
            }
        });
        currentIndex = 0;
        showImage(currentIndex);

        btnPrev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                previousImage();
            }
        });

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                nextImage();
            }
        });
    }

    private void nextImage() {
        if (currentIndex < imageNames.length - 1){
            currentIndex ++ ;
        }else {
            //Toast.makeText(MainActivity.this, "No next image", Toast.LENGTH_LONG).show();
            Snackbar snack = Snackbar.make(linearLayout, "No Next image", Snackbar.LENGTH_LONG)
                    .setAction("Go To First ?", new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            showImage(0);
                            currentIndex = 0;
                        }
                    });
            snack.show();
        }
        showImage(currentIndex);
    }

    private void previousImage() {
        if (currentIndex > 0){
            currentIndex -- ;
        }else {
            //Toast.makeText(MainActivity.this, "No previous image", Toast.LENGTH_LONG).show();
            Snackbar snack = Snackbar.make(linearLayout, "No Previous image", Snackbar.LENGTH_LONG)
                    .setAction("Go To Last ?", new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            showImage(imageNames.length-1);
                            currentIndex = imageNames.length-1;
                        }
                    });
            snack.show();
        }
        showImage(currentIndex);
    }

    private void showImage(int imgIndex) {
        String imageName= this.imageNames[imgIndex];
        int resId= getDrawableResIdByName(imageName);
        if(resId!= 0) {
            this.imageSwitcher.setImageResource(resId);
        }
    }

    // Trouver l'ID de l'image par son som dans le dossier drawable.
    public int getDrawableResIdByName(String resName) {
        String pkgName = this.getPackageName();
        // Return 0 if not found.
        int resID = this.getResources().getIdentifier(resName , "drawable", pkgName);
        Log.i("MyLog", "Res Name: " + resName + "==> Res ID = " + resID);
        return resID;
    }
}