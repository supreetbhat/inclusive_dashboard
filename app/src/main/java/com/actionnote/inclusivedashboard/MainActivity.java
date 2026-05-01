package com.actionnote.inclusivedashboard;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity demonstrating Accessibility Anti-Patterns vs. Best Practices.
 * 
 * This screen shows two profile cards. Card 1 is designed to be difficult for 
 * TalkBack users to navigate, while Card 2 uses Android's Accessibility APIs 
 * to create a seamless experience.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Using standard XML layout instead of Jetpack Compose for this POC
        setContentView(R.layout.activity_main);

        setupInaccessibleCard();
        setupAccessibleCard();
    }

    private void setupInaccessibleCard() {
        // In the XML, bad_follow_button is an ImageView with no focus/role.
        // Even with a click listener, TalkBack won't provide a "Button" hint.
        findViewById(R.id.bad_follow_button).setOnClickListener(v -> 
            Toast.makeText(this, "Followed Jane Doe (Inaccessible Click)", Toast.LENGTH_SHORT).show()
        );
    }

    private void setupAccessibleCard() {
        // The 'Follow' button is a proper Button widget in XML.
        // It automatically handles the "Button" role for screen readers.
        findViewById(R.id.good_follow_button).setOnClickListener(v -> 
            Toast.makeText(this, "Followed John Doe (Accessible Click)", Toast.LENGTH_SHORT).show()
        );

        /* 
           ACCESSIBILITY NOTE: 
           In activity_main.xml, 'good_text_group' has:
           - android:focusable="true"
           - android:contentDescription="John Doe, Senior Developer..."
           
           This creates a "Grouped" experience. TalkBack will highlight the entire 
           name/title/location block as one single element and read the combined description.
        */
    }
}
