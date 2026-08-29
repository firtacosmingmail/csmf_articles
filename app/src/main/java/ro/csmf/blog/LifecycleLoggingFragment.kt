package ro.csmf.blog

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

private const val TAG = "FragmentLifecycle"

class LifecycleLoggingFragment : Fragment() {

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Log.d(TAG, "Fragment#onAttach")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.d(TAG, "Fragment#onCreateView")
        return inflater.inflate(R.layout.fragment_lifecycle, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "Fragment#onViewCreated")
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "Fragment#onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "Fragment#onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "Fragment#onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "Fragment#onStop")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d(TAG, "Fragment#onDestroyView")
    }

    override fun onDetach() {
        super.onDetach()
        Log.d(TAG, "Fragment#onDetach")
    }
}
