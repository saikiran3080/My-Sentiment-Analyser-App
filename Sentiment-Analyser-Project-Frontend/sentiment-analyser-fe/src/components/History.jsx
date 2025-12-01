import { useState, useEffect } from "react";
import axios from "axios";
import "../styles/SentimentApp.css";

export default function History() {
  const [history, setHistory] = useState([]);

  const loadHistory = () => {
    axios
      .get("http://localhost:8080/api/sentiment/history")
      .then((res) => setHistory(res.data.reverse())) // same as SentimentApp
      .catch((err) => console.error(err));
  };

  useEffect(() => {
    loadHistory(); // loads only when component is shown
  }, []);

  const deleteRecord = async (id) => {
    await axios.delete(`http://localhost:8080/api/sentiment/history/${id}`);
    loadHistory();
  };

  const deleteAll = async () => {
    await axios.delete("http://localhost:8080/api/sentiment/history");
    setHistory([]);
  };

  return (
    <div className="history-section">
      <h2 className="history-title">History</h2>

      {history.length === 0 ? (
        <p>No records yet.</p>
      ) : (
        <>
          <button className="delete-all-btn" onClick={deleteAll}>
            Delete All
          </button>

          <ul className="history-list">
            {history.map((item) => (
              <li key={item.id} className="history-item">
                <span>
                  {item.text} → <b>{item.sentiment}</b> (
                  {(item.confidence * 100).toFixed(1)}%)
                </span>

                <button
                  className="delete-btn"
                  onClick={() => deleteRecord(item.id)}
                >
                  Delete
                </button>
              </li>
            ))}
          </ul>
        </>
      )}
    </div>
  );
}
