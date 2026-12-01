// Production excerpt: bounded retries for GET only.
export async function resilientFetch(
  run: () => Promise<Response>,
  method: string,
  pause: (ms: number) => Promise<void> = ms => new Promise(resolve => setTimeout(resolve, ms)),
): Promise<Response> {
  const attempts = method === "GET" ? 3 : 1;
  for (let attempt = 0; ; attempt++) {
    try {
      const response = await run();
      if (![502, 503, 504].includes(response.status) || attempt + 1 >= attempts) return response;
      await response.body?.cancel();
    } catch (error) {
      if (attempt + 1 >= attempts) throw error;
    }
    await pause((attempt + 1) * 3000);
  }
}
