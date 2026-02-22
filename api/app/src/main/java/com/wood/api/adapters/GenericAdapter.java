package com.wood.api.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.wood.api.models.ItemToViewResolverModel;
import com.wood.api.reflection.ReflectionResolver;

import java.util.List;

public class GenericAdapter<E> extends RecyclerView.Adapter<GenericAdapter.GenericViewHolder<E>>
{
    public interface OnItemSelectedLister<E>
    {
        void onClicked(E item);
        void onLongPressed(E item);
        void onDeleted(E item);
        void onUpdated(E item);
    }
    private final Integer updateButtonId,
     deleteButtonId, clickButtonId, longButtonClick;
    private final List<E> list;
    private final OnItemSelectedLister<E> listener;
    private final int layoutId;
    private final List<ItemToViewResolverModel> spinnerIds, editTextIds, textViewIds, switchIds;
    public GenericAdapter(List<E> list, OnItemSelectedLister<E> listener,
                          int idOfViewHolderLayout, List<ItemToViewResolverModel> textViewIds,
                          List<ItemToViewResolverModel> spinnerIds,
                          List<ItemToViewResolverModel> editTextIds,
                          List<ItemToViewResolverModel> switchIds,
                          Integer updateButtonIds,
                          Integer deleteButtonId, Integer clickButtonId, Integer longButtonClick)
    {
        this.updateButtonId = updateButtonIds;
        this.deleteButtonId = deleteButtonId;
        this.longButtonClick = longButtonClick;
        this.clickButtonId = clickButtonId;
        this.spinnerIds = spinnerIds;
        this.textViewIds = textViewIds;
        this.editTextIds = editTextIds;
        this.switchIds = switchIds;
        this.list = list;
        if(this.list == null)
        {
            throw new IllegalArgumentException("List cannot be null");
        }
        this.listener = listener;
        this.layoutId = idOfViewHolderLayout;
    }

    @NonNull
    @Override
    public GenericViewHolder<E> onCreateViewHolder(@NonNull ViewGroup parent, int viewType)
    {
        View view = LayoutInflater.from(parent.getContext()).inflate(this.layoutId, null);
        return new GenericViewHolder<E>(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GenericViewHolder holder, int position) {
        final E item = this.list.get(position);
        holder.bind(item, this.listener, this.updateButtonId,
                this.deleteButtonId,
                this.clickButtonId,
                this.longButtonClick, this.editTextIds,
                this.spinnerIds, this.textViewIds,
                this.switchIds);
    }

    @Override
    public int getItemCount() {
        return this.list.size();
    }

    public static class GenericViewHolder<E> extends RecyclerView.ViewHolder
    {
        public GenericViewHolder(View itemView)
        {
            super(itemView);
        }

        public void bind(E item, OnItemSelectedLister<E> listener,
                         Integer updateButtonId,
                         Integer deleteButtonId, Integer clickButtonId, Integer longButtonClick,
                         List<ItemToViewResolverModel> editTextIds, List<ItemToViewResolverModel>
                                 spinnerIds,List<ItemToViewResolverModel> textViewIds,
                         List<ItemToViewResolverModel> switchIds
                         )
        {
            Button btn;
            if(listener != null) {

                if(deleteButtonId != null) {
                    btn = itemView.findViewById(deleteButtonId);;
                    if (btn != null) {
                        btn.setOnClickListener((v) -> listener.onDeleted(item));
                    }
                }
                if(updateButtonId != null) {
                    btn = itemView.findViewById(updateButtonId);
                    if (btn != null) {
                        btn.setOnClickListener((v) -> listener.onUpdated(item));
                    }
                }
                if(longButtonClick != null) {
                    btn = itemView.findViewById(longButtonClick);
                    if (btn != null) {
                        btn.setOnLongClickListener((v) -> {
                            listener.onLongPressed(item);
                            return true;
                        });
                    }
                }
                if(clickButtonId != null) {
                    btn = itemView.findViewById(clickButtonId);
                    if (btn != null) {
                        btn.setOnClickListener((v) ->
                                listener.onClicked(item));
                    }
                }
            }
            if(textViewIds != null)
            {
                for (var tv: textViewIds)
                {
                    ReflectionResolver.setText(item, tv.itemField, itemView.findViewById(tv.viewId));
                }
            }
            if(editTextIds != null)
            {
                for (var et: editTextIds)
                {
                    ReflectionResolver.setText(item, et.itemField, itemView.findViewById(et.viewId));
                }
            }
            if(spinnerIds != null)
            {
                for (var sp: spinnerIds)
                {
                    ReflectionResolver.setSpinner(item, sp.itemField, itemView.findViewById(sp.viewId));
                }
            }
            if(switchIds != null)
            {
                for (ItemToViewResolverModel itv: switchIds)
                {
                    ReflectionResolver.setSwitch(item, itv.itemField, itemView.findViewById(itv.viewId));
                }
            }
        }
    }
}
