import requests

BASE_URL = "https://jsonplaceholder.typicode.com"


def test_get_post():
    response = requests.get(f"{BASE_URL}/posts/1", timeout=10)

    assert response.status_code == 200
    assert response.json()["id"] == 1


def test_get_all_posts():
    response = requests.get(f"{BASE_URL}/posts", timeout=10)

    assert response.status_code == 200
    assert len(response.json()) == 100


def test_create_post():
    payload = {
        "title": "QA Automation Test",
        "body": "Testing API with Python and pytest",
        "userId": 1
    }

    response = requests.post(
        f"{BASE_URL}/posts",
        json=payload,
        timeout=10
    )

    assert response.status_code == 201
    assert response.json()["title"] == payload["title"]
    assert response.json()["userId"] == payload["userId"]


def test_update_post():
    payload = {
        "id": 1,
        "title": "Updated QA Test",
        "body": "Updated test body",
        "userId": 1
    }

    response = requests.put(
        f"{BASE_URL}/posts/1",
        json=payload,
        timeout=10
    )

    assert response.status_code == 200
    assert response.json()["title"] == payload["title"]


def test_delete_post():
    response = requests.delete(
        f"{BASE_URL}/posts/1",
        timeout=10
    )

    assert response.status_code == 200
