package com.lacosec.mesg;

import com.google.cloud.firestore.*;
import com.lacosec.mesg.dtos.PollResponse;
import com.lacosec.mesg.models.Message;
import com.lacosec.mesg.services.DataService;
import com.lacosec.mesg.services.FCMService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@SpringBootTest
class MesgApplicationTests {

	@Test
	void contextLoads() {
	}

	@Autowired
	DataService dataService;

//	@Autowired
//	FCMService fcmService;

//	@Test
//	void testDataService() {
//		StopWatch stopWatch = new StopWatch();
//		stopWatch.start();
//		dataService.set("testKey", "testValue");
//		dataService.set("testKey2", "testValue2");
//		stopWatch.stop();
//		stopWatch.start();
//		String testValue = dataService.get("testKey");
//		stopWatch.stop();
//		System.out.println("After setting: " + testValue);
//		stopWatch.start();
//		Map<String, String> map = dataService.search("test");
//		stopWatch.stop();
//		System.out.println("After searching: " + map.toString());
//		stopWatch.start();
//		dataService.delete("testKey");
//		stopWatch.stop();
//		dataService.delete("testKey2");
//		String testValueAfterDelete = dataService.get("testKey");
//		System.out.println("After delete: " + testValueAfterDelete);
//		System.out.println(stopWatch.prettyPrint());
//	}


	@Test
	void fireStoreTest() throws ExecutionException, InterruptedException {
//		Map<String, String> data = new HashMap<>();
//		data.put("name", "Arjun");

//		fcmService.sendMessage(data, "fHQL4BpdSsueDr1RIPFkNF:APA91bFtki6acmLsd7EjOnu7OpswjNkghdLkkJSnMYp-Ub_h6QtoygvxmyGUBS0eyH-i-H2XGFZHLmjUrfZdDVorKnmrwXFykmV8xZZoYVeGzSBXr-25dV4");

//		Message message = new Message("sdfsdf", "23ewre", " sdfsdf", "sdfsd", "sdfsdf",
//				"ewrwe", false);
//		Message msg2 = new Message("sdfsd", " sdfsdf", "arjun", "sdfsd", "erererererere", "qqqqq", false);
////		ObjectMapper mapper = new ObjectMapper();
//		dataService.set("users", "id1", message);
//		dataService.set("users", "id2", msg2);
//		firestore.collection("users")
//				.document("id2")
//				.set(message);
//
//		firestore.collection("users")
//				.add(msg2);

//
//		PollResponse pollResponse = new PollResponse(true, List.of(message, msg2), 2);
//
////		firestore.collection("polls")
////				.add(pollResponse);
//
//		QuerySnapshot snapshots = firestore.collection("polls")
//				.get()
//				.get();
//
//		int count = 0;
//		PollResponse pollResponse2 = null;
//		for (QueryDocumentSnapshot document : snapshots.getDocuments()) {
//			count++;
//			if(count == 2)
//				break;
//			System.out.println(document.getId());
//			WriteResult res = firestore.collection("polls").document(document.getId())
//					.delete()
//					.get();
//			System.out.println(res.getUpdateTime());
//			pollResponse2 = document.toObject(PollResponse.class);
//		}
//		System.out.println(pollResponse2);
//
//		QuerySnapshot q = firestore.collection("users")
//				.whereEqualTo("name", "Arjun")
//				.get()
//				.get();
//		if(!q.getDocuments().isEmpty()) {
//			q.getDocuments().forEach(System.out::println);
//		}
	}
//
//	@Test
//	void fcmTest() throws ExecutionException, InterruptedException {
//		Map<String, Object> data = new HashMap<>();
//		data.put("name", "Arjun");
//
//
//	}
}
