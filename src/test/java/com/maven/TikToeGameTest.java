// package com.maven;

// import java.io.IOException;

// import org.asynchttpclient.util.Assertions;
// import org.junit.Test;
// import org.testng.annotations.AfterClass;
// import org.testng.annotations.BeforeClass;

// import ro.altom.altunitytester.AltUnityDriver;
// import ro.altom.altunitytester.AltUnityDriver.By;
// import ro.altom.altunitytester.AltUnityObject;
// import ro.altom.altunitytester.Commands.FindObject.AltFindObjectsParams;
// import ro.altom.altunitytester.Commands.FindObject.AltWaitForObjectsParams;
// import ro.altom.altunitytester.Commands.UnityCommand.AltLoadSceneParams;

// public class TikToeGameTest {

//     private static AltUnityDriver altDriver;

//     @BeforeClass
//     public static void setUp() throws IOException {
//             // AltReversePortForwarding.reversePortForwardingAndroid();
//             altDriver = new AltUnityDriver();
//     }

//     @AfterClass
//     public static void tearDown() throws Exception {
//             altDriver.stop();
//             // AltReversePortForwarding.removeReversePortForwardingAndroid();
//     }

//     @Test
//     public void openClosePanelTest() {
//             altDriver.loadScene(new AltLoadSceneParams.Builder("Scene 2 Draggable Panel").build());

//             AltFindObjectsParams altFindObjectsParametersCamera = new AltFindObjectsParams.Builder(
//                             altDriver.findObject(By.PATH), "//Main Camera")
//                             .build();
//             AltUnityObject camera = altDriver.findObject(altFindObjectsParametersCamera);

//             AltFindObjectsParams closeButtonObjectsParameters = new AltFindObjectsParams.Builder(
//                             altDriver.findObjects(org.openqa.selenium.By.name(null)), "Close Button")
//                             .withCamera(altDriver.By.ID, String.valueOf(camera.id))
//                             .build();
//             altDriver.findObject(closeButtonObjectsParameters).tap();

//             AltFindObjectsParams buttonObjectsParameters = new AltFindObjectsParams.Builder(
//                             altDriver.By.NAME, "Button")
//                             .withCamera(altDriver.By.ID, String.valueOf(camera.id))
//                             .build();
//             altDriver.findObject(buttonObjectsParameters).tap();

//             AltFindObjectsParams panelObjectsParameters = new AltFindObjectsParams.Builder(
//                             altDriver.By.NAME, "Panel")
//                             .withCamera(altDriver.By.ID, String.valueOf(camera.id))
//                             .build();
//             AltWaitForObjectsParams panelWaitForObjectsParameters = new AltWaitForObjectsParams.Builder(
//                             panelObjectsParameters).build();
//             AltUnityObject panelElement = altDriver.waitForObject(panelWaitForObjectsParameters);

//             Assertions.assertTrue(panelElement.isEnabled());
//     }
// }