package com.example.proyek

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.example.proyek.databinding.LayoutListJamurBinding

class JamurRecyclerAdapter : RecyclerView.Adapter<JamurRecyclerAdapter.JamurViewHolder>() {
    private var items: List<ListObjJamur> = ArrayList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JamurViewHolder {
        val binding = LayoutListJamurBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return JamurViewHolder(binding)
    }

    override fun onBindViewHolder(holder: JamurViewHolder, position: Int) {
        holder.bind(items[position])
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetilJamur::class.java).apply {
                putExtra("namaJamur", items[position].nama)
                putExtra("fotoJamur", items[position].posterUrl)
                putExtra("deskripsiJamur", items[position].deskripsi)
            }
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = items.size

    fun submitList(jamurList: List<ListObjJamur>) {
        items = jamurList
        notifyDataSetChanged()
    }

    class JamurViewHolder(private val binding: LayoutListJamurBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ListObjJamur) {
            binding.namaJamur.text = item.nama
            val requestOptions = RequestOptions()
                .placeholder(R.drawable.ic_launcher_background)  // Pastikan file ini ada di drawable
                .error(R.drawable.ic_launcher_background)
            Glide.with(itemView.context)
                .applyDefaultRequestOptions(requestOptions)
                .load(item.posterUrl)  // Pastikan URL atau path gambar valid
                .into(binding.gambarJamur)
        }
    }
}
