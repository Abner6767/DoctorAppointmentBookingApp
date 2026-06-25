package com.example.slotify;

import android.content.Context;
import android.view.*;
import android.widget.*;

import java.util.ArrayList;

public class ChatAdapter extends BaseAdapter {

    Context context;
    ArrayList<String> chats;
    ArrayList<String> messages;
    ArrayList<Integer> images;

    public ChatAdapter(Context context,
                       ArrayList<String> chats,
                       ArrayList<String> messages,
                       ArrayList<Integer> images) {

        this.context = context;
        this.chats = chats;
        this.messages = messages;
        this.images = images;
    }

    @Override
    public int getCount() {
        return chats.size();
    }

    @Override
    public Object getItem(int position) {
        return chats.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.chat_list, parent, false);
        }

        TextView name = convertView.findViewById(R.id.chatName);
        TextView msg = convertView.findViewById(R.id.chatLastMessage);
        ImageView img = convertView.findViewById(R.id.chatImage);

        name.setText(chats.get(position));


        if (position < messages.size()) {
            msg.setText(messages.get(position));
        } else {
            msg.setText("Tap to start chatting");
        }


        if (position < images.size()) {
            img.setImageResource(images.get(position));
        } else {
            img.setImageResource(R.drawable.user);
        }

        return convertView;
    }
}