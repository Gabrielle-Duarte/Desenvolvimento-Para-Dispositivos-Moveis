package com.example.app;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class AppAdapter extends ArrayAdapter<ApplicationInfo> {

    Context mContext;
    int mResourceLayout;

    public AppAdapter(Context context, int resource, List<ApplicationInfo> objects) {
        super(context, resource, objects);
        this.mContext = context;
        this.mResourceLayout = resource;
    }



    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(mContext);
        convertView = inflater.inflate(mResourceLayout, parent, false);
        //associar os componentes visuais com variaveis locais

        ImageView imageView = convertView.findViewById(R.id.imageView);
        TextView tvAppname = convertView.findViewById(R.id.tvNome);

        ApplicationInfo appInfo = getItem(position);

        if(appInfo == null){
            return convertView;
        }
        return convertView;
    }
}

