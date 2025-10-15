package com.andyheredia.rickandmorty.ui.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.andyheredia.rickandmorty.R

class HeroAdapter: RecyclerView.Adapter<HeroAdapter.HeroViewHolder>() {

    private val data = mutableListOf<String>()

    fun addItems(heros: List<String>) {
        val originSize = data.size
        data.addAll(heros)
        notifyItemRangeChanged(originSize, heros.size)
    }

    class HeroViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
        private val tvHeroName = itemView.findViewById<TextView>(R.id.superhero_name)

        fun bind(heroName: String) {
            tvHeroName.text = heroName
        }
    }
    // Crea los viewHolders, las celdas
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): HeroViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_hero, parent, false)
        return HeroViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: HeroViewHolder,
        position: Int
    ) {
        holder.bind(data.get(position))
    }

    override fun getItemCount(): Int {
        return data.size
    }


}