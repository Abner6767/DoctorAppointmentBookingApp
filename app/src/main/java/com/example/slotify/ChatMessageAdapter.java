package com.example.slotify;

import android.content.Context;
import android.view.*;
import android.widget.*;

import java.util.ArrayList;

public class ChatMessageAdapter extends BaseAdapter {

    Context context;
    ArrayList<String> messages;

    public ChatMessageAdapter(Context context, ArrayList<String> messages) {
        this.context = context;
        this.messages = messages;
    }

    @Override
    public int getCount() {
        return messages.size();
    }

    @Override
    public Object getItem(int position) {
        return messages.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public int getViewTypeCount() {
        return 2; // user + clinic
    }

    @Override
    public int getItemViewType(int position) {
        if (messages.get(position).startsWith("You:"))
            return 1; // user
        else
            return 0; // clinic
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        String msg = messages.get(position);
        int type = getItemViewType(position);

        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);

            if (type == 0)
                convertView = inflater.inflate(R.layout.chat_item_clinic, parent, false);
            else
                convertView = inflater.inflate(R.layout.chat_item_user, parent, false);
        }

        TextView text = convertView.findViewById(R.id.messageText);

        // remove "You:" for cleaner UI
        if (type == 1)
            text.setText(msg.replace("You: ", ""));
        else
            text.setText(msg);

        return convertView;
    }
}