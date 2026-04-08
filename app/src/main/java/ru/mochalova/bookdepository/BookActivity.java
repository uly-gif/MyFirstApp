package ru.mochalova.bookdepository;

import androidx.fragment.app.Fragment;

public class BookActivity extends SingleFragmentActivity {
    @Override
    protected Fragment createFragment() {
        return new BookFragment();
    }
}
