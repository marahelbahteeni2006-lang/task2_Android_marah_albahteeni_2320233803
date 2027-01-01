package com.example.affirmationsapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        List<Affirmation> myDataset = new ArrayList<>();
        myDataset.add(new Affirmation("كل شروق هو فرصة جديدة لتبدأ من حيث توقفت وتجعل الغد أجمل مما حلمت.", R.drawable.marah1));
        myDataset.add(new Affirmation("الطريق إلى القمة يحتاج صبراً، لكن المشهد من الأعلى يستحق كل خطوة.", R.drawable.marah2));
        myDataset.add(new Affirmation("حتى في أصعب الظروف، هناك دائماً مساحة لبداية تزهر من جديد.", R.drawable.marah3));
        myDataset.add(new Affirmation("لا تتوقف عندما تتعب، توقف فقط عندما تنتهي.", R.drawable.marah4));
        myDataset.add(new Affirmation("سقف طموحك هو السماء، فلا ترضَ بأقل مما تستحق.", R.drawable.marah5));
        myDataset.add(new Affirmation("تخلَّ عن مخاوفك، وحلّق عالياً نحو أحلامك.", R.drawable.marah6));

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setAdapter(new ItemAdapter(myDataset));
        recyclerView.setHasFixedSize(true);
    }
}