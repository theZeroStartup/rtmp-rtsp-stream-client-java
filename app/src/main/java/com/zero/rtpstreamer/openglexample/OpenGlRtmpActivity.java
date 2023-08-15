/*
 * Copyright (C) 2021 pedroSG94.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.zero.rtpstreamer.openglexample;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.media.Image;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.zero.encoder.input.gl.SpriteGestureController;
import com.zero.encoder.input.gl.render.filters.AnalogTVFilterRender;
import com.zero.encoder.input.gl.render.filters.AndroidViewFilterRender;
import com.zero.encoder.input.gl.render.filters.BasicDeformationFilterRender;
import com.zero.encoder.input.gl.render.filters.BeautyFilterRender;
import com.zero.encoder.input.gl.render.filters.BlackFilterRender;
import com.zero.encoder.input.gl.render.filters.BlurFilterRender;
import com.zero.encoder.input.gl.render.filters.BrightnessFilterRender;
import com.zero.encoder.input.gl.render.filters.CartoonFilterRender;
import com.zero.encoder.input.gl.render.filters.ChromaFilterRender;
import com.zero.encoder.input.gl.render.filters.CircleFilterRender;
import com.zero.encoder.input.gl.render.filters.ColorFilterRender;
import com.zero.encoder.input.gl.render.filters.ContrastFilterRender;
import com.zero.encoder.input.gl.render.filters.DuotoneFilterRender;
import com.zero.encoder.input.gl.render.filters.EarlyBirdFilterRender;
import com.zero.encoder.input.gl.render.filters.EdgeDetectionFilterRender;
import com.zero.encoder.input.gl.render.filters.ExposureFilterRender;
import com.zero.encoder.input.gl.render.filters.FireFilterRender;
import com.zero.encoder.input.gl.render.filters.GammaFilterRender;
import com.zero.encoder.input.gl.render.filters.GlitchFilterRender;
import com.zero.encoder.input.gl.render.filters.GreyScaleFilterRender;
import com.zero.encoder.input.gl.render.filters.HalftoneLinesFilterRender;
import com.zero.encoder.input.gl.render.filters.Image70sFilterRender;
import com.zero.encoder.input.gl.render.filters.LamoishFilterRender;
import com.zero.encoder.input.gl.render.filters.MoneyFilterRender;
import com.zero.encoder.input.gl.render.filters.NegativeFilterRender;
import com.zero.encoder.input.gl.render.filters.NoFilterRender;
import com.zero.encoder.input.gl.render.filters.PixelatedFilterRender;
import com.zero.encoder.input.gl.render.filters.PolygonizationFilterRender;
import com.zero.encoder.input.gl.render.filters.RGBSaturationFilterRender;
import com.zero.encoder.input.gl.render.filters.RainbowFilterRender;
import com.zero.encoder.input.gl.render.filters.RippleFilterRender;
import com.zero.encoder.input.gl.render.filters.RotationFilterRender;
import com.zero.encoder.input.gl.render.filters.SaturationFilterRender;
import com.zero.encoder.input.gl.render.filters.SepiaFilterRender;
import com.zero.encoder.input.gl.render.filters.SharpnessFilterRender;
import com.zero.encoder.input.gl.render.filters.SnowFilterRender;
import com.zero.encoder.input.gl.render.filters.SwirlFilterRender;
import com.zero.encoder.input.gl.render.filters.TemperatureFilterRender;
import com.zero.encoder.input.gl.render.filters.ZebraFilterRender;
import com.zero.encoder.input.gl.render.filters.object.GifObjectFilterRender;
import com.zero.encoder.input.gl.render.filters.object.ImageObjectFilterRender;
import com.zero.encoder.input.gl.render.filters.object.SurfaceFilterRender;
import com.zero.encoder.input.gl.render.filters.object.TextObjectFilterRender;
import com.zero.encoder.input.video.Camera2ApiManager;
import com.zero.encoder.input.video.CameraOpenException;
import com.zero.encoder.utils.gl.TranslateTo;
import com.zero.rtmp.utils.ConnectCheckerRtmp;
import com.zero.rtplibrary.rtmp.RtmpCamera2;
import com.zero.rtplibrary.view.OpenGlView;
import com.zero.rtpstreamer.R;
import com.zero.rtpstreamer.databinding.ActivityOpenGlBinding;
import com.zero.rtpstreamer.utils.PathUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import dagger.hilt.android.AndroidEntryPoint;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/**
 * More documentation see:
 * {@link com.zero.rtplibrary.base.Camera1Base}
 * {@link com.zero.rtplibrary.rtmp.RtmpCamera1}
 */
@AndroidEntryPoint
public class OpenGlRtmpActivity extends AppCompatActivity
    implements ConnectCheckerRtmp, View.OnClickListener, SurfaceHolder.Callback,
    View.OnTouchListener, Camera2ApiManager.ImageCallback {

  private RtmpCamera2 rtmpCamera2;
  private Button button;
  private ImageView bRecord;
  private EditText etUrl;
  private ImageView saveUrl;

  private String currentDateAndTime = "";
  private File folder;
  private OpenGlView openGlView;
  private SpriteGestureController spriteGestureController = new SpriteGestureController();

  private OpenGlViewModel viewModel;

  private ActivityOpenGlBinding binding;

  private static final SparseIntArray ORIENTATIONS = new SparseIntArray(4);

  static {
    ORIENTATIONS.append(Surface.ROTATION_0, 90);
    ORIENTATIONS.append(Surface.ROTATION_90, 0);
    ORIENTATIONS.append(Surface.ROTATION_180, 270);
    ORIENTATIONS.append(Surface.ROTATION_270, 180);
  }

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    binding = ActivityOpenGlBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());
    viewModel = new ViewModelProvider(this).get(OpenGlViewModel.class);
    folder = PathUtils.getRecordPath();
    openGlView = findViewById(R.id.surfaceView);
    button = findViewById(R.id.b_start_stop);
    button.setOnClickListener(this);
    saveUrl = findViewById(R.id.btnSaveUrl);
    saveUrl.setOnClickListener(this);
    bRecord = findViewById(R.id.b_record);
    bRecord.setOnClickListener(this);
    ImageView zoom = findViewById(R.id.addZoomBtn);
    zoom.setOnClickListener(this);
    ImageView unzoom = findViewById(R.id.unzoomBtn);
    unzoom.setOnClickListener(this);
    ImageView switchCamera = findViewById(R.id.switch_camera);
    switchCamera.setOnClickListener(this);
    etUrl = findViewById(R.id.et_rtp_url);
    etUrl.setHint(R.string.hint_rtmp);
    etUrl.setText(viewModel.getUrl());
    rtmpCamera2 = new RtmpCamera2(openGlView, this, viewModel.getZoom());
    openGlView.getHolder().addCallback(this);
    openGlView.setOnTouchListener(this);
  }


  private void setupCameraFocusControls() {
    CameraCharacteristics characteristics = rtmpCamera2.getCameraCharacteristics();

    if (characteristics != null) {
      Float minFocusDistance = characteristics.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
      Float maxFocusDistance = characteristics.get(CameraCharacteristics.LENS_INFO_HYPERFOCAL_DISTANCE);

      binding.focusSlider.setValue(viewModel.getFocus());
      binding.focusSlider.setValueFrom(maxFocusDistance);
      binding.focusSlider.setValueTo(minFocusDistance);
      rtmpCamera2.setFocusDistance(binding.focusSlider.getValue());

      binding.focusSlider.addOnChangeListener((slider, value, fromUser) -> {
        rtmpCamera2.setFocusDistance(value);
        viewModel.saveFocus(value);
      });
    }
  }

  @Override
  public boolean onCreateOptionsMenu(Menu menu) {
    getMenuInflater().inflate(R.menu.gl_menu, menu);
    return true;
  }

  @Override
  public boolean onOptionsItemSelected(MenuItem item) {
    //Stop listener for image, text and gif stream objects.
    spriteGestureController.stopListener();
    switch (item.getItemId()) {
      case R.id.e_d_fxaa:
        rtmpCamera2.getGlInterface().enableAA(!rtmpCamera2.getGlInterface().isAAEnabled());
        Toast.makeText(this,
            "FXAA " + (rtmpCamera2.getGlInterface().isAAEnabled() ? "enabled" : "disabled"),
            Toast.LENGTH_SHORT).show();
        return true;
      //filters. NOTE: You can change filter values on fly without reset the filter.
      // Example:
      // ColorFilterRender color = new ColorFilterRender()
      // rtmpCamera1.setFilter(color);
      // color.setRGBColor(255, 0, 0); //red tint
      case R.id.no_filter:
        rtmpCamera2.getGlInterface().setFilter(new NoFilterRender());
        return true;
      case R.id.analog_tv:
        rtmpCamera2.getGlInterface().setFilter(new AnalogTVFilterRender());
        return true;
      case R.id.android_view:
        AndroidViewFilterRender androidViewFilterRender = new AndroidViewFilterRender();
        androidViewFilterRender.setView(findViewById(R.id.switch_camera));
        rtmpCamera2.getGlInterface().setFilter(androidViewFilterRender);
        return true;
      case R.id.basic_deformation:
        rtmpCamera2.getGlInterface().setFilter(new BasicDeformationFilterRender());
        return true;
      case R.id.beauty:
        rtmpCamera2.getGlInterface().setFilter(new BeautyFilterRender());
        return true;
      case R.id.black:
        rtmpCamera2.getGlInterface().setFilter(new BlackFilterRender());
        return true;
      case R.id.blur:
        rtmpCamera2.getGlInterface().setFilter(new BlurFilterRender());
        return true;
      case R.id.brightness:
        rtmpCamera2.getGlInterface().setFilter(new BrightnessFilterRender());
        return true;
      case R.id.cartoon:
        rtmpCamera2.getGlInterface().setFilter(new CartoonFilterRender());
        return true;
      case R.id.chroma:
        ChromaFilterRender chromaFilterRender = new ChromaFilterRender();
        rtmpCamera2.getGlInterface().setFilter(chromaFilterRender);
        chromaFilterRender.setImage(BitmapFactory.decodeResource(getResources(), R.drawable.bg_chroma));
        return true;
      case R.id.circle:
        rtmpCamera2.getGlInterface().setFilter(new CircleFilterRender());
        return true;
      case R.id.color:
        rtmpCamera2.getGlInterface().setFilter(new ColorFilterRender());
        return true;
      case R.id.contrast:
        rtmpCamera2.getGlInterface().setFilter(new ContrastFilterRender());
        return true;
      case R.id.duotone:
        rtmpCamera2.getGlInterface().setFilter(new DuotoneFilterRender());
        return true;
      case R.id.early_bird:
        rtmpCamera2.getGlInterface().setFilter(new EarlyBirdFilterRender());
        return true;
      case R.id.edge_detection:
        rtmpCamera2.getGlInterface().setFilter(new EdgeDetectionFilterRender());
        return true;
      case R.id.exposure:
        rtmpCamera2.getGlInterface().setFilter(new ExposureFilterRender());
        return true;
      case R.id.fire:
        rtmpCamera2.getGlInterface().setFilter(new FireFilterRender());
        return true;
      case R.id.gamma:
        rtmpCamera2.getGlInterface().setFilter(new GammaFilterRender());
        return true;
      case R.id.glitch:
        rtmpCamera2.getGlInterface().setFilter(new GlitchFilterRender());
        return true;
      case R.id.gif:
        setGifToStream();
        return true;
      case R.id.grey_scale:
        rtmpCamera2.getGlInterface().setFilter(new GreyScaleFilterRender());
        return true;
      case R.id.halftone_lines:
        rtmpCamera2.getGlInterface().setFilter(new HalftoneLinesFilterRender());
        return true;
      case R.id.image:
        setImageToStream();
        return true;
      case R.id.image_70s:
        rtmpCamera2.getGlInterface().setFilter(new Image70sFilterRender());
        return true;
      case R.id.lamoish:
        rtmpCamera2.getGlInterface().setFilter(new LamoishFilterRender());
        return true;
      case R.id.money:
        rtmpCamera2.getGlInterface().setFilter(new MoneyFilterRender());
        return true;
      case R.id.negative:
        rtmpCamera2.getGlInterface().setFilter(new NegativeFilterRender());
        return true;
      case R.id.pixelated:
        rtmpCamera2.getGlInterface().setFilter(new PixelatedFilterRender());
        return true;
      case R.id.polygonization:
        rtmpCamera2.getGlInterface().setFilter(new PolygonizationFilterRender());
        return true;
      case R.id.rainbow:
        rtmpCamera2.getGlInterface().setFilter(new RainbowFilterRender());
        return true;
      case R.id.rgb_saturate:
        RGBSaturationFilterRender rgbSaturationFilterRender = new RGBSaturationFilterRender();
        rtmpCamera2.getGlInterface().setFilter(rgbSaturationFilterRender);
        //Reduce green and blue colors 20%. Red will predominate.
        rgbSaturationFilterRender.setRGBSaturation(1f, 0.8f, 0.8f);
        return true;
      case R.id.ripple:
        rtmpCamera2.getGlInterface().setFilter(new RippleFilterRender());
        return true;
      case R.id.rotation:
        RotationFilterRender rotationFilterRender = new RotationFilterRender();
        rtmpCamera2.getGlInterface().setFilter(rotationFilterRender);
        rotationFilterRender.setRotation(90);
        return true;
      case R.id.saturation:
        rtmpCamera2.getGlInterface().setFilter(new SaturationFilterRender());
        return true;
      case R.id.sepia:
        rtmpCamera2.getGlInterface().setFilter(new SepiaFilterRender());
        return true;
      case R.id.sharpness:
        rtmpCamera2.getGlInterface().setFilter(new SharpnessFilterRender());
        return true;
      case R.id.snow:
        rtmpCamera2.getGlInterface().setFilter(new SnowFilterRender());
        return true;
      case R.id.swirl:
        rtmpCamera2.getGlInterface().setFilter(new SwirlFilterRender());
        return true;
      case R.id.surface_filter:
        SurfaceFilterRender surfaceFilterRender =
            new SurfaceFilterRender(new SurfaceFilterRender.SurfaceReadyCallback() {
              @Override
              public void surfaceReady(SurfaceTexture surfaceTexture) {
                //You can render this filter with other api that draw in a surface. for example you can use VLC
                MediaPlayer mediaPlayer =
                    MediaPlayer.create(OpenGlRtmpActivity.this, R.raw.big_bunny_240p);
                mediaPlayer.setSurface(new Surface(surfaceTexture));
                mediaPlayer.start();
              }
            });
        rtmpCamera2.getGlInterface().setFilter(surfaceFilterRender);
        //Video is 360x240 so select a percent to keep aspect ratio (50% x 33.3% screen)
        surfaceFilterRender.setScale(50f, 33.3f);
        spriteGestureController.setBaseObjectFilterRender(surfaceFilterRender); //Optional
        return true;
      case R.id.temperature:
        rtmpCamera2.getGlInterface().setFilter(new TemperatureFilterRender());
        return true;
      case R.id.text:
        setTextToStream();
        return true;
      case R.id.zebra:
        rtmpCamera2.getGlInterface().setFilter(new ZebraFilterRender());
        return true;
      default:
        return false;
    }
  }

  private void setTextToStream() {
    TextObjectFilterRender textObjectFilterRender = new TextObjectFilterRender();
    rtmpCamera2.getGlInterface().setFilter(textObjectFilterRender);
    textObjectFilterRender.setText("Hello world", 22, Color.RED);
    textObjectFilterRender.setDefaultScale(rtmpCamera2.getStreamWidth(),
        rtmpCamera2.getStreamHeight());
    textObjectFilterRender.setPosition(TranslateTo.CENTER);
    spriteGestureController.setBaseObjectFilterRender(textObjectFilterRender); //Optional
  }

  private void setImageToStream() {
    ImageObjectFilterRender imageObjectFilterRender = new ImageObjectFilterRender();
    rtmpCamera2.getGlInterface().setFilter(imageObjectFilterRender);
    imageObjectFilterRender.setImage(
        BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher));
    imageObjectFilterRender.setDefaultScale(rtmpCamera2.getStreamWidth(),
        rtmpCamera2.getStreamHeight());
    imageObjectFilterRender.setPosition(TranslateTo.RIGHT);
    spriteGestureController.setBaseObjectFilterRender(imageObjectFilterRender); //Optional
    spriteGestureController.setPreventMoveOutside(false); //Optional
  }

  private void setGifToStream() {
    try {
      GifObjectFilterRender gifObjectFilterRender = new GifObjectFilterRender();
      gifObjectFilterRender.setGif(getResources().openRawResource(R.raw.banana));
      rtmpCamera2.getGlInterface().setFilter(gifObjectFilterRender);
      gifObjectFilterRender.setDefaultScale(rtmpCamera2.getStreamWidth(),
          rtmpCamera2.getStreamHeight());
      gifObjectFilterRender.setPosition(TranslateTo.BOTTOM);
      spriteGestureController.setBaseObjectFilterRender(gifObjectFilterRender); //Optional
    } catch (IOException e) {
      Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
    }
  }

  @Override
  public void onConnectionStartedRtmp(String rtmpUrl) {
  }

  @Override
  public void onConnectionSuccessRtmp() {
    runOnUiThread(new Runnable() {
      @Override
      public void run() {
        Toast.makeText(OpenGlRtmpActivity.this, "Connection success", Toast.LENGTH_SHORT).show();
      }
    });
  }

  @Override
  public void onConnectionFailedRtmp(final String reason) {
    runOnUiThread(new Runnable() {
      @Override
      public void run() {
        Toast.makeText(OpenGlRtmpActivity.this, "Connection failed. " + reason, Toast.LENGTH_SHORT)
            .show();
        rtmpCamera2.stopStream();
        button.setText(R.string.start_button);
      }
    });
  }

  @Override
  public void onNewBitrateRtmp(long bitrate) {

  }

  @Override
  public void onDisconnectRtmp() {
    runOnUiThread(new Runnable() {
      @Override
      public void run() {
        Toast.makeText(OpenGlRtmpActivity.this, "Disconnected", Toast.LENGTH_SHORT).show();
      }
    });
  }

  @Override
  public void onAuthErrorRtmp() {
    runOnUiThread(new Runnable() {
      @Override
      public void run() {
        Toast.makeText(OpenGlRtmpActivity.this, "Auth error", Toast.LENGTH_SHORT).show();
      }
    });
  }

  @Override
  public void onAuthSuccessRtmp() {
    runOnUiThread(new Runnable() {
      @Override
      public void run() {
        Toast.makeText(OpenGlRtmpActivity.this, "Auth success", Toast.LENGTH_SHORT).show();
      }
    });
  }

  @Override
  public void onClick(View view) {
    switch (view.getId()) {
      case R.id.btnSaveUrl:
        viewModel.saveUrl(etUrl.getText().toString().trim());
        break;
      case R.id.addZoomBtn:
        float zoom = (rtmpCamera2.getZoom() < 1.0F) ? 1.0F : rtmpCamera2.getZoom() + 1;
        viewModel.saveZoom(zoom);
        rtmpCamera2.setZoom(zoom);
        break;
      case R.id.unzoomBtn:
        float unZoom = rtmpCamera2.getZoom() - 1;
        viewModel.saveZoom(unZoom);
        rtmpCamera2.setZoom(unZoom);
        break;
      case R.id.b_start_stop:
        if (!rtmpCamera2.isStreaming()) {
          if (rtmpCamera2.isRecording()
              || rtmpCamera2.prepareAudio() && rtmpCamera2.prepareVideo(viewModel.getZoom())) {
            button.setText(R.string.stop_button);
            rtmpCamera2.startStream(etUrl.getText().toString());
          } else {
            Toast.makeText(this, "Error preparing stream, This device cant do it",
                Toast.LENGTH_SHORT).show();
          }
        } else {
          button.setText(R.string.start_button);
          rtmpCamera2.stopStream();
        }
        break;
      case R.id.switch_camera:
        try {
          rtmpCamera2.switchCamera();
        } catch (CameraOpenException e) {
          Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
        break;
      case R.id.b_record:
        if (!rtmpCamera2.isRecording()) {
          try {
            if (!folder.exists()) {
              folder.mkdir();
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault());
            currentDateAndTime = sdf.format(new Date());
            if (!rtmpCamera2.isStreaming()) {
              if (rtmpCamera2.prepareAudio() && rtmpCamera2.prepareVideo(viewModel.getZoom())) {
                rtmpCamera2.startRecord(
                    folder.getAbsolutePath() + "/" + currentDateAndTime + ".mp4");
                rtmpCamera2.addImageListener(1, this);
                bRecord.setImageResource(R.drawable.baseline_stop_24);
                Toast.makeText(this, "Recording... ", Toast.LENGTH_SHORT).show();
              } else {
                Toast.makeText(this, "Error preparing stream, This device cant do it",
                    Toast.LENGTH_SHORT).show();
              }
            } else {
              rtmpCamera2.startRecord(folder.getAbsolutePath() + "/" + currentDateAndTime + ".mp4");
              bRecord.setImageResource(R.drawable.baseline_stop_24);
              Toast.makeText(this, "Recording... ", Toast.LENGTH_SHORT).show();
            }
          } catch (IOException e) {
            rtmpCamera2.stopRecord();
            PathUtils.updateGallery(this, folder.getAbsolutePath() + "/" + currentDateAndTime + ".mp4");
            bRecord.setImageResource(R.drawable.baseline_fiber_manual_record_24);
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
          }
        } else {
          rtmpCamera2.stopRecord();
          rtmpCamera2.removeImageListener();
          PathUtils.updateGallery(this, folder.getAbsolutePath() + "/" + currentDateAndTime + ".mp4");
          bRecord.setImageResource(R.drawable.baseline_fiber_manual_record_24);
          Toast.makeText(this,
              "file " + currentDateAndTime + ".mp4 saved in " + folder.getAbsolutePath(),
              Toast.LENGTH_SHORT).show();
          currentDateAndTime = "";
        }
        break;
      default:
        break;
    }
  }

  @Override
  public void surfaceCreated(SurfaceHolder surfaceHolder) {

  }

  @Override
  public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i1, int i2) {
    rtmpCamera2.startPreview();
    setupCameraFocusControls();
  }

  @Override
  public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    if (rtmpCamera2.isRecording()) {
      rtmpCamera2.stopRecord();
      PathUtils.updateGallery(this, folder.getAbsolutePath() + "/" + currentDateAndTime + ".mp4");
      bRecord.setImageResource(R.drawable.baseline_fiber_manual_record_24);
      Toast.makeText(this,
          "file " + currentDateAndTime + ".mp4 saved in " + folder.getAbsolutePath(),
          Toast.LENGTH_SHORT).show();
      currentDateAndTime = "";
    }
    if (rtmpCamera2.isStreaming()) {
      rtmpCamera2.stopStream();
      button.setText(getResources().getString(R.string.start_button));
    }
    rtmpCamera2.stopPreview();
  }

  @Override
  public boolean onTouch(View view, MotionEvent motionEvent) {
    if (spriteGestureController.spriteTouched(view, motionEvent)) {
      spriteGestureController.moveSprite(view, motionEvent);
      spriteGestureController.scaleSprite(motionEvent);
      return true;
    }
    return false;
  }

  @Override
  public void onImageAvailable(Image image, int orientation) {
    saveImageToFile(image, orientation);
    image.close();
  }

  private void saveImageToFile(Image image, int sensorOrientation) {
    ByteBuffer buffer = image.getPlanes()[0].getBuffer();
    byte[] bytes = new byte[buffer.remaining()];
    buffer.get(bytes);

    int rotation = getWindowManager().getDefaultDisplay().getRotation();
    int jpegOrientation = getJpegOrientation(sensorOrientation, rotation);

    Bitmap bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);

    int orientation = getResources().getConfiguration().orientation;
    if (orientation == Configuration.ORIENTATION_PORTRAIT) {
      // Rotate the bitmap to the desired orientation
      Log.d("TAG", "saveImageToFile: " + jpegOrientation);
      Matrix matrix = new Matrix();
      matrix.postRotate(jpegOrientation);
      bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }
    else if (rotation == 3) {
      // Rotate the bitmap to the desired orientation
      Matrix matrix = new Matrix();
      matrix.postRotate(180);
      bitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    File imageFile = createImageFile();
    try (FileOutputStream output = new FileOutputStream(imageFile)) {
      bitmap.compress(Bitmap.CompressFormat.JPEG, 100, output);
      Log.d("TAG", "Image saved: " + imageFile.getAbsolutePath());
      uploadImage(imageFile);
    } catch (IOException e) {
      Log.d("TAG", "saveImageToFile: " + e.getMessage());
      e.printStackTrace();
    }
  }

  private void uploadImage(File file) {
    RequestBody requestFile =
            RequestBody.create(file, MediaType.parse("multipart/form-data"));

    // MultipartBody.Part is used to send also the actual file name
    MultipartBody.Part body =
            MultipartBody.Part.createFormData("image", file.getName(), requestFile);

    viewModel.uploadFrame(body);
  }

  private File createImageFile() {
    File folder = PathUtils.getImagesPath();
    String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
    String imageFileName = "IMG_" + timestamp + ".jpg";
    return new File(folder, imageFileName);
  }

  private int getJpegOrientation(int sensorOrientation, int rotation) {
    int deviceOrientation = ORIENTATIONS.get(rotation);
    int surfaceRotation = ORIENTATIONS.get(Surface.ROTATION_0);
    int jpegOrientation = (sensorOrientation - deviceOrientation + 360) % 360;
    return (jpegOrientation + surfaceRotation) % 360;
  }
}