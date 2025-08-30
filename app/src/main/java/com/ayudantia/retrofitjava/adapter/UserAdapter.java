package com.ayudantia.retrofitjava.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ayudantia.retrofitjava.R;
import com.ayudantia.retrofitjava.model.User;

import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.ViewHolderClass>{
    private List<User> users;

    public UserAdapter(List<User> users) {
        this.users=users;
    }

    @NonNull
    @Override
    public ViewHolderClass onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView= LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_layout,parent,false);
        return new ViewHolderClass(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderClass holder, int position) {
        User currentUser=users.get(position);
        holder.userEmail.setText(currentUser.getEmail());
        holder.userName.setText(currentUser.getName());
    }

    @Override
    public int getItemCount() {
        return users.size();
    }

    public class ViewHolderClass extends RecyclerView.ViewHolder{
        TextView userName;
        TextView userEmail;
        public ViewHolderClass(View itemView){
            super(itemView);
            userName=itemView.findViewById(R.id.userName);
            userEmail=itemView.findViewById(R.id.userEmail);

        }
    }
}
