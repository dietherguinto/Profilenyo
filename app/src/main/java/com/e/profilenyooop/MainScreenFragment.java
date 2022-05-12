package com.e.profilenyooop;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.Image;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.journeyapps.barcodescanner.BarcodeEncoder;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class MainScreenFragment extends Fragment {

    ImageView QRImage;
    TextView fullName, bDay, phoneNumber, email, address;
    Button saveBtn;
    boolean imageClicked = false;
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
        saveBtn =view.findViewById(R.id.saveBtn);

        fullName.setText(manager.FullNameFormat());
        bDay.setText(manager.GetBirthDate());
        phoneNumber.setText(manager.number);
        email.setText(manager.email);
        address.setText(manager.GetFullAddr());
        CreateQRImage(manager.getFirebaseAuth().getCurrentUser().getUid());

        QRImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ImageOnClick();
            }
        });
        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    DownloadImage();
                } catch (IOException e) {
                    e.printStackTrace();
                    Toast.makeText(getActivity(), "Something went wrong", Toast.LENGTH_SHORT).show();
                }
            }
        });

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
    void ImageOnClick(){
        if(!imageClicked){
            imageClicked=true;
            saveBtn.setVisibility(View.VISIBLE);
        }
        else{
            imageClicked=false;
            saveBtn.setVisibility(View.INVISIBLE);
        }
    }
    void DownloadImage() throws IOException {
        BitmapDrawable draw = (BitmapDrawable) QRImage.getDrawable();
        Bitmap bitmap = draw.getBitmap();

        FileOutputStream outputStream=null;
        File sdCard = Environment.getExternalStorageDirectory();
        File dir = new File(sdCard.getAbsolutePath()+"/Profilenyo");
        dir.mkdirs();
        String fileName = "QR_"+ manager.lastName+"_"+manager.firstName+".jpg";
        File outFile = new File(dir, fileName);
        outputStream = new FileOutputStream(outFile);
        bitmap.compress(Bitmap.CompressFormat.JPEG,100, outputStream);
        outputStream.flush();
        outputStream.close();

        Toast.makeText(getActivity(), "Saved!", Toast.LENGTH_SHORT).show();

    }
}
