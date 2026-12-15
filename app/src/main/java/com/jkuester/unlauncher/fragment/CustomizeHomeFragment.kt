package com.jkuester.unlauncher.fragment

import android.content.res.Configuration
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.ComponentActivity
import androidx.constraintlayout.widget.ConstraintSet
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.jkuester.unlauncher.bindings.setupAddHomeAppButton
import com.jkuester.unlauncher.bindings.setupCustomizeQuickButtonsBackButton
import com.jkuester.unlauncher.bindings.setupHomeAppsList
import com.jkuester.unlauncher.bindings.setupQuickButtonIcons
import com.jkuester.unlauncher.datasource.DataRepository
import com.jkuester.unlauncher.datastore.proto.QuickButtonPreferences
import com.jkuester.unlauncher.datastore.proto.UnlauncherApps
import com.sduduzog.slimlauncher.R
import com.sduduzog.slimlauncher.databinding.CustomizeHomeBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class CustomizeHomeFragment : Fragment() {
    @Inject
    lateinit var iActivity: ComponentActivity
    @Inject
    lateinit var iFragmentManager: FragmentManager
    @Inject
    lateinit var quickButtonPreferencesRepo: DataRepository<QuickButtonPreferences>
    @Inject
    lateinit var appsRepo: DataRepository<UnlauncherApps>

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? =
        inflater.inflate(R.layout.customize_home, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (view.resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
            val layout = CustomizeHomeBinding.bind(view).root
            ConstraintSet().apply {
                clone(layout)
                clear(R.id.add_home_app, ConstraintSet.TOP)
                connect(R.id.add_home_app, ConstraintSet.BOTTOM, R.id.quick_button_center, ConstraintSet.TOP)
                constrainHeight(R.id.customise_home_apps_list, ConstraintSet.MATCH_CONSTRAINT)
                connect(R.id.customise_home_apps_list, ConstraintSet.BOTTOM, R.id.add_home_app, ConstraintSet.TOP)
                applyTo(layout)
            }
        }
        CustomizeHomeBinding
            .bind(view)
            .also(setupCustomizeQuickButtonsBackButton(iActivity))
            .also(setupQuickButtonIcons(quickButtonPreferencesRepo, iFragmentManager))
            .also(setupAddHomeAppButton(appsRepo))
            .also(setupHomeAppsList(appsRepo, iFragmentManager))
    }
}
