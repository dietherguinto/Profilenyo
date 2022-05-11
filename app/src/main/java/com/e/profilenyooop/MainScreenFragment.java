package com.e.profilenyooop;

import android.graphics.Bitmap;
import android.media.Image;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.journeyapps.barcodescanner.BarcodeEncoder;

public class MainScreenFragment extends Fragment {

    ImageView QRImage;
    TextView fullName, bDay, phoneNumber, email, address;
    ApplicationManager manager = ApplicationManager.getInstance();
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_main_screen,container,false);

        QRImage = view.findViewById(R.id.QRImage);
        fullName = view.findViewById(R.id.main_Name);
        bDay = view.findViewById(R.id.main_bDay);
        phoneNumber = view.findViewById(R.id.main_phoneNumber);
        email = view.findViewById(R.id.main_email);
        address = view.findViewById(R.id.main_address);

        fullName.setText(manager.FullNameFormat());
        bDay.setText(manager.GetBirthDate());
        phoneNumber.setText(manager.number);
        email.setText(manager.email);
        address.setText(manager.GetFullAddr());
        CreateQRImage(manager.getFirebaseAuth().getCurrentUser().getUid());

        return view;
    }
    public void CreateQRImage(String text){
        MultiFormatWriter mWriter = new MultiFormatWriter();
        try {
            BitMatrix mMatrix = mWriter.encode(text, BarcodeFormat.QR_CODE,200,200);
            BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
            Bitmap bitMap = barcodeEncoder.createBitmap(mMatrix);
            QRImage.setImageBitmap(bitMap);
        } catch (WriterException e) {
            e.printStackTrace();
        }
    }
}
