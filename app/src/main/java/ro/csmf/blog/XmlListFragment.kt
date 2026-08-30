package ro.csmf.blog

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class XmlListFragment : Fragment(R.layout.fragment_xml_list) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val items = sampleItems().toMutableList()
        val adapter = XmlListAdapter(items)

        view.findViewById<RecyclerView>(R.id.recycler_view).apply {
            layoutManager = LinearLayoutManager(requireContext())
            this.adapter = adapter
        }

        view.findViewById<Button>(R.id.button_add).setOnClickListener {
            adapter.addItem("Item ${items.size + 1}")
        }
    }
}
