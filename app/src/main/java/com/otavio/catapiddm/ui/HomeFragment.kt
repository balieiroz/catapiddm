package com.otavio.catapiddm.ui.home

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.otavio.catapiddm.adapter.CatAdapter
import com.otavio.catapiddm.databinding.FragmentHomeBinding
import com.otavio.catapiddm.ui.dialog.CatInfoDialog
import com.otavio.catapiddm.viewmodel.CatViewModel

class HomeFragment : Fragment() {

    private lateinit var b: FragmentHomeBinding
    private val viewModel: CatViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        b = FragmentHomeBinding.inflate(inflater, container, false)

        b.recyclerView.layoutManager = LinearLayoutManager(requireContext())

        viewModel.cats.observe(viewLifecycleOwner) { list ->
            b.recyclerView.adapter = CatAdapter(list) { cat ->
                CatInfoDialog(cat.url).show(parentFragmentManager, "modal_cat")
            }
        }

        viewModel.fetchCats()

        return b.root
    }
}
