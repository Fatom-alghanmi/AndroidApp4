package com.trios2025dej.androidapp4.adapters

import android.view.*
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.trios2025dej.androidapp4.R
import com.trios2025dej.androidapp4.model.Destination

class DestinationAdapter(
    private val destinations: MutableList<Destination>,
    private val onItemClick: (Destination) -> Unit,
    private val onFavoriteChanged: () -> Unit
) : RecyclerView.Adapter<DestinationAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.destinationImage)
        val name: TextView = view.findViewById(R.id.nameText)
        val country: TextView = view.findViewById(R.id.countryText)
        val favIcon: ImageView = view.findViewById(R.id.favIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_destination, parent, false))

    override fun getItemCount() = destinations.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val destination = destinations[position]
        holder.image.setImageResource(destination.imageResId)
        holder.name.text = destination.name
        holder.country.text = destination.country

        // Set favorite icon
        holder.favIcon.setImageResource(
            if (destination.isFavorite) R.drawable.ic_favorite else R.drawable.ic_favorite_border
        )

        // Favorite click with small animation
        holder.favIcon.setOnClickListener {
            destination.isFavorite = !destination.isFavorite
            notifyItemChanged(position)
            val scaleAnim = AnimationUtils.loadAnimation(holder.itemView.context, R.anim.scale_fav)
            holder.favIcon.startAnimation(scaleAnim)
            onFavoriteChanged()
        }

        // Item click opens details with slight scale animation for fun
        holder.itemView.setOnClickListener {
            val anim = AnimationUtils.loadAnimation(holder.itemView.context, R.anim.scale_up)
            holder.itemView.startAnimation(anim)
            onItemClick(destination)
        }
    }
}
