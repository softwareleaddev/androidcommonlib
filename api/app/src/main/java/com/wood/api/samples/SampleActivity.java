package com.wood.api.samples;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.wood.api.R;
import com.wood.api.adapters.GenericAdapter;
import com.wood.api.models.ItemToViewResolverModel;

import java.util.ArrayList;
import java.util.Arrays;

public class SampleActivity extends AppCompatActivity
{
    @Override
    public void onCreate(Bundle savedStateBundle)
    {
        super.onCreate(savedStateBundle);
        LinearLayout ll = new LinearLayout(this);
        ll.setOrientation(LinearLayout.VERTICAL);
        var layoutParams = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        ll.setLayoutParams(layoutParams);
        RecyclerView recyclerView = new RecyclerView(this);
        var list = new ArrayList<ItemModel>();
        list.add(new ItemModel(1, "Apple"));
        list.add(new ItemModel(2, "Orange"));
        recyclerView.setLayoutParams(new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        recyclerView.setAdapter(
                new GenericAdapter(list,
                null,
                        R.layout.item_sample,
                        Arrays.asList(new ItemToViewResolverModel[]{ new ItemToViewResolverModel("name", R.id.name)}),
                    null, null, null,null, null, null, null));
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ll.addView(recyclerView);
        setContentView(ll);
    }

    public static class ItemModel
    {
        public int id;
        public String name;
        public ItemModel()
        {

        }
        public ItemModel(int id, String name)
        {
            this.id = id;
            this.name = name;
        }
    }
}
