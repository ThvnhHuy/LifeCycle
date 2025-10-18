package com.example.lifecycle;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements InputFragment.OnInputListener {

    private InputFragment inputFragment;
    private DisplayFragment displayFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Log.d("MainActivity", "OnCreate");
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (savedInstanceState == null) {
            inputFragment = new InputFragment();
            displayFragment = new DisplayFragment();
            getSupportFragmentManager().beginTransaction()
                    .add(R.id.fragmentContainer, displayFragment, "DisplayFragmentTag")
                    .hide(displayFragment)
                    .add(R.id.fragmentContainer, inputFragment, "InputFragmentTag")
                    .commit();
        } else {
            inputFragment = (InputFragment) getSupportFragmentManager().findFragmentByTag("InputFragmentTag");
            displayFragment = (DisplayFragment) getSupportFragmentManager().findFragmentByTag("DisplayFragmentTag");
        }

        Button sendToFragmentButton = findViewById(R.id.button_send_to_fragment);
        sendToFragmentButton.setOnClickListener(v -> {
            if (inputFragment != null) {
                if (!inputFragment.isVisible()) {
                    getSupportFragmentManager().beginTransaction()
                            .hide(displayFragment)
                            .show(inputFragment)
                            .commit();
                }
                inputFragment.updateText("Hello Data from Activity");
            }
        });
    }

    @Override
    public void sendInput(String input) {
        if (displayFragment != null) {
            getSupportFragmentManager().beginTransaction()
                    .hide(inputFragment)
                    .show(displayFragment)
                    .commit();
            displayFragment.updateText("Data from Fragment: " + input);
        }
    }

    @Override
    protected void onStart() {
        Log.d("MainActivity", "OnStart");
        super.onStart();
    }

    @Override
    protected void onResume() {
        Log.d("MainActivity", "OnResume");
        super.onResume();
    }

    @Override
    protected void onPause() {
        Log.d("MainActivity", "OnPause");
        super.onPause();
    }

    @Override
    protected void onStop() {
        Log.d("MainActivity", "OnStop");
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        Log.d("MainActivity", "OnDestroy");
        super.onDestroy();
    }
}
