package com.example.poc4.adaptor
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.poc4.R
import com.example.poc4.model.User

class UserAdaptor(private var userList: List<User>) :
    RecyclerView.Adapter<UserAdaptor.UserViewHolder>() {

    class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val textName: TextView = itemView.findViewById(R.id.textName)
        private val textUsername: TextView = itemView.findViewById(R.id.textUsername)
        private val textEmail: TextView = itemView.findViewById(R.id.textEmail)

        fun bind(user: User?) {
            textName.text = user?.name ?:"NO NAME"
            textUsername.text = user?.username ?:"NO USER_NAME"
            textEmail.text = user?.email ?:"NO EMAIL"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_user, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind(userList[position])
    }

    override fun getItemCount() = userList.size

    fun updateData(newList: List<User>) {
        userList = newList
        notifyDataSetChanged()
    }
}
