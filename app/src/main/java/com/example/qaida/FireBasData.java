package com.example.qaida;

import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class FireBasData extends AppCompatActivity {

    TextView fajrText, duhrText, asrText, maghribText, ishaText, dayDate, currentTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fire_bas_data);

        fajrText = findViewById(R.id.fajr);
        duhrText = findViewById(R.id.duhr);
        asrText = findViewById(R.id.asr);
        maghribText = findViewById(R.id.maghrib);
        ishaText = findViewById(R.id.isha);
        dayDate = findViewById(R.id.dayDate);
        currentTime = findViewById(R.id.currentTime);

        // Format today's date as key: yyyy-MM-dd
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat keyFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String todayKey = keyFormat.format(calendar.getTime());

        // Format for display: Sunday, 4th May, 2025
        SimpleDateFormat dayFormat = new SimpleDateFormat("EEEE", Locale.ENGLISH);
        SimpleDateFormat dateNumber = new SimpleDateFormat("d", Locale.ENGLISH);
        SimpleDateFormat monthYearFormat = new SimpleDateFormat("MMMM, yyyy", Locale.ENGLISH);

        int date = Integer.parseInt(dateNumber.format(calendar.getTime()));
        String suffix = getDayOfMonthSuffix(date);

        String formattedDate = dayFormat.format(calendar.getTime()) + ", " + date + suffix + " " +
                monthYearFormat.format(calendar.getTime());
        dayDate.setText(formattedDate);

        // Show current time
        SimpleDateFormat timeFormat = new SimpleDateFormat("h:mm a", Locale.getDefault());
        currentTime.setText("বর্তমান সময়: " + timeFormat.format(calendar.getTime()));

        // Get today's prayer times from Firebase
        DatabaseReference dbRef = FirebaseDatabase.getInstance()
                .getReference("prayerTimes")
                .child(todayKey);

        dbRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    fajrText.setText("ফজর: " + snapshot.child("fajr").getValue(String.class));
                    duhrText.setText("যুহর: " + snapshot.child("duhr").getValue(String.class));
                    asrText.setText("আসর: " + snapshot.child("asr").getValue(String.class));
                    maghribText.setText("মাগরিব: " + snapshot.child("maghrib").getValue(String.class));
                    ishaText.setText("ইশা: " + snapshot.child("isha").getValue(String.class));
                } else {
                    fajrText.setText("ফজর: তথ্য পাওয়া যায়নি");
                    duhrText.setText("যুহর: ");
                    asrText.setText("আসর: ");
                    maghribText.setText("মাগরিব: ");
                    ishaText.setText("ইশা: ");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                fajrText.setText("ডেটা লোড করতে ব্যর্থ");
            }
        });
    }

    private String getDayOfMonthSuffix(final int n) {
        if (n >= 11 && n <= 13) return "th";
        switch (n % 10) {
            case 1: return "st";
            case 2: return "nd";
            case 3: return "rd";
            default: return "th";
        }
    }
}
