package git.artdeell.mojo.fragments;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import git.artdeell.mojo.R;

/** Developers screen: names and pictures of the people behind this build. */
public class DevelopersFragment extends Fragment {
    public static final String TAG = "DevelopersFragment";

    public DevelopersFragment() {
        super(R.layout.fragment_developers);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        int[] avatars = {R.id.dev_vr_image, R.id.dev_human_image, R.id.dev_7md_image};
        for (int id : avatars) {
            View v = view.findViewById(id);
            if (v != null) v.setClipToOutline(true); // circular avatars
        }
    }
}
