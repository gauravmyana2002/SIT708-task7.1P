package com.example.myapplication;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private final String[] categories = {"Electronics", "Pets", "Wallets", "Keys", "Bags", "Documents", "Other"};
    private final String[] filterCategories = {"All", "Electronics", "Pets", "Wallets", "Keys", "Bags", "Documents", "Other"};

    private LostFoundDbHelper dbHelper;
    private View homeScreen;
    private View createScreen;
    private View listScreen;
    private View detailScreen;
    private RadioButton lostRadio;
    private Spinner categorySpinner;
    private Spinner filterSpinner;
    private EditText titleInput;
    private EditText contactInput;
    private EditText descriptionInput;
    private EditText dateInput;
    private EditText locationInput;
    private ImageView selectedImageView;
    private LinearLayout listingsContainer;
    private TextView emptyText;
    private TextView detailTitle;
    private TextView detailDate;
    private TextView detailLocation;
    private TextView detailDescription;
    private TextView detailContact;
    private ImageView detailImage;
    private Button detailRemoveButton;
    private Uri selectedImageUri;

    private final ActivityResultLauncher<String[]> imagePickerLauncher =
            registerForActivityResult(new ActivityResultContracts.OpenDocument(), uri -> {
                if (uri == null) {
                    return;
                }
                getContentResolver().takePersistableUriPermission(uri, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION);
                selectedImageUri = uri;
                selectedImageView.setImageURI(uri);
                selectedImageView.setAlpha(1f);
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new LostFoundDbHelper(this);
        bindViews();
        setupSpinners();
        setupActions();
        showHome();
    }

    private void bindViews() {
        homeScreen = findViewById(R.id.homeScreen);
        createScreen = findViewById(R.id.createScreen);
        listScreen = findViewById(R.id.listScreen);
        detailScreen = findViewById(R.id.detailScreen);
        lostRadio = findViewById(R.id.lostRadio);
        categorySpinner = findViewById(R.id.categorySpinner);
        filterSpinner = findViewById(R.id.filterSpinner);
        titleInput = findViewById(R.id.titleInput);
        contactInput = findViewById(R.id.contactInput);
        descriptionInput = findViewById(R.id.descriptionInput);
        dateInput = findViewById(R.id.dateInput);
        locationInput = findViewById(R.id.locationInput);
        selectedImageView = findViewById(R.id.selectedImageView);
        listingsContainer = findViewById(R.id.listingsContainer);
        emptyText = findViewById(R.id.emptyText);
        detailTitle = findViewById(R.id.detailTitle);
        detailDate = findViewById(R.id.detailDate);
        detailLocation = findViewById(R.id.detailLocation);
        detailDescription = findViewById(R.id.detailDescription);
        detailContact = findViewById(R.id.detailContact);
        detailImage = findViewById(R.id.detailImage);
        detailRemoveButton = findViewById(R.id.detailRemoveButton);
    }

    private void setupSpinners() {
        categorySpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories));
        filterSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, filterCategories));
        filterSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                loadListings();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                loadListings();
            }
        });
    }

    private void setupActions() {
        findViewById(R.id.createAdvertButton).setOnClickListener(v -> showCreate());
        findViewById(R.id.showItemsButton).setOnClickListener(v -> showList());
        findViewById(R.id.createBackButton).setOnClickListener(v -> showHome());
        findViewById(R.id.listBackButton).setOnClickListener(v -> showHome());
        findViewById(R.id.detailBackButton).setOnClickListener(v -> showList());
        findViewById(R.id.pickImageButton).setOnClickListener(v -> imagePickerLauncher.launch(new String[]{"image/*"}));
        findViewById(R.id.saveButton).setOnClickListener(v -> savePost());
    }

    private void showHome() {
        showOnly(homeScreen);
    }

    private void showCreate() {
        if (TextUtils.isEmpty(dateInput.getText().toString().trim())) {
            dateInput.setText(new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date()));
        }
        showOnly(createScreen);
    }

    private void showList() {
        loadListings();
        showOnly(listScreen);
    }

    private void showDetail(LostFoundItem item) {
        detailTitle.setText(item.getType() + " " + item.getTitle());
        detailDate.setText(DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT).format(new Date(item.getCreatedAt())));
        detailLocation.setText("At " + item.getLocation());
        detailDescription.setText(item.getDescription() + "\n\nCategory: " + item.getCategory());
        detailContact.setText("Phone: " + item.getContact());
        detailImage.setImageURI(Uri.parse(item.getImageUri()));
        detailRemoveButton.setOnClickListener(v -> {
            dbHelper.deleteItem(item.getId());
            Toast.makeText(this, "Advert removed.", Toast.LENGTH_SHORT).show();
            showList();
        });
        showOnly(detailScreen);
    }

    private void showOnly(View visibleScreen) {
        homeScreen.setVisibility(visibleScreen == homeScreen ? View.VISIBLE : View.GONE);
        createScreen.setVisibility(visibleScreen == createScreen ? View.VISIBLE : View.GONE);
        listScreen.setVisibility(visibleScreen == listScreen ? View.VISIBLE : View.GONE);
        detailScreen.setVisibility(visibleScreen == detailScreen ? View.VISIBLE : View.GONE);
    }

    private void savePost() {
        String title = clean(titleInput);
        String description = clean(descriptionInput);
        String location = clean(locationInput);
        String contact = clean(contactInput);

        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(description)
                || TextUtils.isEmpty(location) || TextUtils.isEmpty(contact)) {
            Toast.makeText(this, "Please complete all fields.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedImageUri == null) {
            Toast.makeText(this, "Please upload an image for this post.", Toast.LENGTH_SHORT).show();
            return;
        }

        dbHelper.insertItem(
                lostRadio.isChecked() ? "Lost" : "Found",
                title,
                categorySpinner.getSelectedItem().toString(),
                description,
                location,
                contact,
                selectedImageUri.toString());
        clearForm();
        Toast.makeText(this, "Advert saved.", Toast.LENGTH_SHORT).show();
        showList();
    }

    private String clean(EditText input) {
        return input.getText().toString().trim();
    }

    private void clearForm() {
        titleInput.setText("");
        contactInput.setText("");
        descriptionInput.setText("");
        dateInput.setText(new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date()));
        locationInput.setText("");
        selectedImageUri = null;
        selectedImageView.setImageResource(R.drawable.ic_image_placeholder);
        selectedImageView.setAlpha(0.72f);
        lostRadio.setChecked(true);
    }

    private void loadListings() {
        listingsContainer.removeAllViews();
        String filter = filterSpinner.getSelectedItem() == null ? "All" : filterSpinner.getSelectedItem().toString();
        List<LostFoundItem> items = dbHelper.getItems(filter);
        emptyText.setVisibility(items.isEmpty() ? View.VISIBLE : View.GONE);

        for (LostFoundItem item : items) {
            TextView row = new TextView(this);
            row.setText(item.getType() + " " + item.getTitle() + " ...");
            row.setTextColor(getColor(R.color.text_primary));
            row.setTextSize(16f);
            row.setPadding(12, 12, 12, 12);
            row.setBackgroundResource(R.drawable.list_row_background);
            row.setOnClickListener(v -> showDetail(item));
            listingsContainer.addView(row);
        }
    }
}
