const BASE_URL =
    "http://127.0.0.1:8080";

export async function registerUser(
    username,
    password
) {

    const response =
        await fetch(
            `${BASE_URL}/register`,
            {
                method: "POST",

                headers: {
                    "Content-Type": "text/plain"
                },

                body:
                    `${username},${password}`
            }
        );

    return await response.text();
}

export async function loginUser(
    username,
    password
) {

    const response =
        await fetch(
            `${BASE_URL}/login`,
            {
                method: "POST",

                headers: {
                    "Content-Type": "text/plain"
                },

                body:
                    `${username},${password}`
            }
        );

    return await response.text();
}