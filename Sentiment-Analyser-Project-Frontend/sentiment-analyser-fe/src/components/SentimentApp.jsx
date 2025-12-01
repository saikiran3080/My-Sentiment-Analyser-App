import React, { useState } from "react";
import axios from "axios";
import History from "./History";
import "../styles/SentimentApp.css";

function SentimentApp() {
  const [text, setText] = useState("");
  const [result, setResult] = useState(null);
  const [showHistory, setShowHistory] = useState(false);
  const [loading, setLoading] = useState(false);

  const analyzeSentiment = async () => {
    if (!text.trim()) return;

    setLoading(true);
    setResult(null);

    try {
      const res = await axios.post(
        "http://localhost:8080/api/sentiment/analyze",
        { text }
      );

      setResult(res.data);
    } catch (err) {
      console.log(err);
    }

    setLoading(false);
    setText("");
  };

  return (
    <div className="app-container">
      <h1 className="app-title">Sentiment Analyzer 💬</h1>

      {/* Input Card */}
      <div className="input-card">
        <textarea
          value={text}
          onChange={(e) => setText(e.target.value)}
          placeholder="Type something..."
          rows="4"
          className="input-textarea"
        ></textarea>

        <button onClick={analyzeSentiment} className="analyze-btn">
          Analyze
        </button>
      </div>

      {loading && (
        <div className="modern-loader">
          <div className="loader-circle"></div>
        </div>
      )}

      {/* Result */}
      {result && (
        <div className="result-card">
          <h3>Result:</h3>
          <p>
            <b>Sentiment:</b> {result.sentiment}
          </p>
          <p>
            <b>Confidence:</b> {(result.confidence * 100).toFixed(2)}%
          </p>
        </div>
      )}

      {/* Show/Hide History */}
      <button
        className="toggle-history-btn"
        onClick={() => setShowHistory(!showHistory)}
      >
        {showHistory ? "Hide History" : "Show History"}
      </button>

      {/* History Component */}
      {showHistory && <History />}
    </div>
  );
}

export default SentimentApp;
